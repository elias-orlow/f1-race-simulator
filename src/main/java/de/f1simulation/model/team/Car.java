package de.f1simulation.model.team;

import de.f1simulation.model.communication.RadioMessage;
import de.f1simulation.model.communication.TelemetryMessage;

import java.util.Objects;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;

/**
 * A race car. It is only the task of a driver thread (Runnable); it does not know
 * which thread runs it. Creating, starting and interrupting the thread is the job of
 * whoever owns the cars (the RaceController).
 * <p>
 * Stop contract: interrupting the thread that runs this car ends the car with
 * {@link CarState#STOPPED}.
 * <p>
 * Communication with other threads (the Team):
 * <ul>
 *   <li>Telemetry (car to team): the car writes a {@link TelemetryMessage} after every segment.</li>
 *   <li>Radio (team to car): after every segment the car checks, without waiting, whether a {@link RadioMessage} has arrived.</li>
 * </ul>
 * The car never waits for the team. Therefore, the team cannot block the car, and no circular wait between
 * car and team is possible.
 */
public class Car implements Runnable {

    private static final double TIRE_WEAR_PER_SEGMENT = 0.02;   // TODO: placeholder, later depends on driving
    private static final long PIT_STOP_MILLIS = 20;             // TODO: placeholder, later done by the pit crew

    private final UUID carId;
    private final int segmentsPerLap;
    private final int totalLaps;
    private final long millisPerSegment;   // smaller = faster car

    /** Telemetry channel (car to team). The car is only a writer. */
    private final BlockingQueue<TelemetryMessage> telemetry;

    /** Radio channel (team to car). The car is only a writer. */
    private final Queue<RadioMessage> radio;

    // Written by the car thread only, read by other threads -> volatile
    private volatile CarState state = CarState.NOT_STARTED;
    private volatile int segmentIndex = 0;
    private volatile int lapsCompleted = 0;
    private volatile double tireWear = 0.0;
    private volatile int pitStops = 0;

    // Written by the car thread only, so no volatile needed.
    private boolean pitRequested = false;

    public Car(UUID carId, int segmentsPerLap, int totalLaps, long millisPerSegment,
               BlockingQueue<TelemetryMessage> telemetry, Queue<RadioMessage> radio) {
        this.carId = carId;
        this.segmentsPerLap = segmentsPerLap;
        this.totalLaps = totalLaps;
        this.millisPerSegment = millisPerSegment;
        this.telemetry = Objects.requireNonNull(telemetry);
        this.radio = Objects.requireNonNull(radio);
    }

    /** Executed by whatever thread the owner of this car creates for it. */
    @Override
    public void run() {
        state = CarState.DRIVING;
        try {
            while (lapsCompleted < totalLaps) {
                Thread.sleep(millisPerSegment);
                advanceOneSegment(); // drive through one segment
                sendTelemetry();
                readRadio();

                // The pit opportunity is at the start/finish line. TODO: Define pit entry of the real track.
                if (pitRequested && segmentIndex == 0 && lapsCompleted < totalLaps){
                    pitStop();
                }
            }
            state = CarState.FINISHED;
        } catch (InterruptedException e) {
            state = CarState.STOPPED;
            Thread.currentThread().interrupt();                 // keep the interrupt flag
        }
    }

    private void advanceOneSegment(){
        segmentIndex = (segmentIndex + 1) % segmentsPerLap;
        tireWear = Math.min(1.0, tireWear + TIRE_WEAR_PER_SEGMENT);

        if (segmentIndex == 0) { // back at the start line
            lapsCompleted++;
        }
    }

    /** Communication: car -> team. */
    private void sendTelemetry() {
        telemetry.offer(new TelemetryMessage(carId, lapsCompleted, tireWear, pitStops));
    }

    /** Communication: team -> car. poll() returns null if nothing has arrived. */
    private void readRadio() {
        RadioMessage message;
        while ((message = radio.poll()) != null) {
            if (message.command() == RadioMessage.Command.BOX_NEXT_OPPORTUNITY) {
                pitRequested = true;
            }
        }
    }

    private void pitStop() throws InterruptedException
    {
        state = CarState.IN_PIT;
        Thread.sleep(PIT_STOP_MILLIS);
        tireWear = 0.0;
        pitStops++; // single writer, so ++ on volatile is fine
        pitRequested = false;
        state = CarState.DRIVING;
    }

    public UUID getCarId() { return carId; }
    public CarState getState() { return state; }
    public int getSegmentIndex() { return segmentIndex; }
    public int getLapsCompleted() { return lapsCompleted; }
}