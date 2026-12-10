package de.f1simulation.model;

import java.util.Objects;
import java.util.concurrent.BlockingQueue;

/**
 * A race car. It is only the task of a driver thread (Runnable); it does not know
 * which thread runs it. Creating, starting and interrupting the thread is the job of
 * whoever owns the cars (the RaceController).
 * <p>
 * Stop contract: interrupting the thread that runs this car ends the car with
 * {@link CarState#STOPPED}.
 * <p>
 * Communication with other threads:
 * <ul>
 *   <li>out: completed laps are put into a shared queue ({@link LapEvent})</li>
 *   <li>readable state (volatile): state, segment, laps</li>
 * </ul>
 */
public class Car implements Runnable {

    private final String name;
    private final int segmentsPerLap;
    private final int totalLaps;
    private final long millisPerSegment;   // smaller = faster car

    /** The only object this car shares with the team. The car is the producer. */
    private final BlockingQueue<LapEvent> lapEvents;

    // Written by the car thread only, read by other threads -> volatile
    private volatile CarState state = CarState.NOT_STARTED;
    private volatile int segmentIndex = 0;
    private volatile int lapsCompleted = 0;

    public Car(String name, int segmentsPerLap, int totalLaps, long millisPerSegment,
               BlockingQueue<LapEvent> lapEvents) {
        this.name = Objects.requireNonNull(name);
        this.segmentsPerLap = segmentsPerLap;
        this.totalLaps = totalLaps;
        this.millisPerSegment = millisPerSegment;
        this.lapEvents = Objects.requireNonNull(lapEvents);
    }

    /** Executed by whatever thread the owner of this car creates for it. */
    @Override
    public void run() {
        state = CarState.DRIVING;
        long lapStartNanos = System.nanoTime();
        try {
            while (lapsCompleted < totalLaps) {
                Thread.sleep(millisPerSegment);                 // drive through one segment
                segmentIndex = (segmentIndex + 1) % segmentsPerLap;
                if (segmentIndex == 0) {                        // back at the start line
                    long now = System.nanoTime();
                    long lapTimeMs = (now - lapStartNanos) / 1_000_000;
                    lapStartNanos = now;
                    lapsCompleted++;

                    // COMMUNICATION: hand the information to the team thread
                    lapEvents.put(new LapEvent(name, lapsCompleted, lapTimeMs));
                }
            }
            state = CarState.FINISHED;
        } catch (InterruptedException e) {
            state = CarState.STOPPED;
            Thread.currentThread().interrupt();                 // keep the interrupt flag
        }
    }

    public String getName() { return name; }
    public CarState getState() { return state; }
    public int getSegmentIndex() { return segmentIndex; }
    public int getLapsCompleted() { return lapsCompleted; }
}