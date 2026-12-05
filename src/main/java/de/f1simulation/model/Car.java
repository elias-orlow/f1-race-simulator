package de.f1simulation.model;

/**
 * A car that works like a thread.
 * It "drives" by sleeping for a while per segment and counts
 * its laps.
 */
public class Car implements Runnable
{
    private final String name;
    private final int segmentsPerLap;
    private final int totalLaps;
    private final long millisPerSegment; // smaller = faster car

    private Thread thread;

    // Written by the car thread only, read by other threads. -> volatile
    private volatile CarState state = CarState.NOT_STARTED;
    private volatile int segmentIndex = 0;
    private volatile int lapsCompleted = 0;

    public Car (String name, int segmentsPerLap, int totalLaps, long millisPerSegment) {
        this.name = name;
        this.segmentsPerLap = segmentsPerLap;
        this.totalLaps = totalLaps;
        this.millisPerSegment = millisPerSegment;
    }

    // === Thread Management ===

    /** Creates a new thread for this car and starts it. */
    public void start() {
        thread = new Thread(this, "Car-" + name);
        thread.start();
    }

    /** Asks the car thread to stop. Works even while the thread is sleeping. */
    public void stop() {
        if (thread != null) {
            thread.interrupt();
        }
    }

    /** Waits until the car thread has ended. */
    public void join() throws InterruptedException {
        if (thread != null) {
            thread.join();
        }
    }

    /** What the new thread executes. */
    @Override
    public void run() {
        state = CarState.DRIVING;
        try {
            while (lapsCompleted < totalLaps) {
                Thread.sleep(millisPerSegment);                 // drive through one segment
                segmentIndex = (segmentIndex + 1) % segmentsPerLap;
                if (segmentIndex == 0) {                        // back at the start line
                    lapsCompleted++;
                }
            }
            state = CarState.FINISHED;
        } catch (InterruptedException e) {
            state = CarState.STOPPED;
            Thread.currentThread().interrupt();                 // keep the interrupt flag
        }
    }

    // === Read Access ===

    public String getName() { return name; }
    public CarState getState() { return state; }
    public int getSegmentIndex() { return segmentIndex; }
    public int getLapsCompleted() { return lapsCompleted; }
}
