package de.f1simulation.model.team;

import de.f1simulation.model.communication.RadioMessage;
import de.f1simulation.model.communication.TelemetryMessage;
import de.f1simulation.model.track.RaceTrack;
import de.f1simulation.model.track.Tile;

import java.util.ArrayList;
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
    private final int driverNumber; // unique id for GUI (1-99)
    private final RaceTrack raceTrack; // current race track for calculating next possible tiles
    private final double speedRate; // determines sleep time (ratio, not absolute value)

    /** Currently occupied tile */
    private Tile lastTile;

    /** Next tile to occupy */
    private Tile nextTile;

    /** Possible next tiles when advancing one tile */
    private ArrayList<Tile> possibleNextTiles;

    /** Telemetry channel (car to team). The car is only a writer. */
    private final BlockingQueue<TelemetryMessage> telemetry;

    /** Radio channel (team to car). The car is only a writer. */
    private final Queue<RadioMessage> radio;

    // Written by the car thread only, read by other threads -> volatile
    private volatile CarState state = CarState.NOT_STARTED;
    private volatile double tireWear = 0.0;
    private volatile int pitStops = 0;

    // Written by the car thread only, so no volatile needed.
    private boolean pitRequested = false;

    public Car(UUID carId, int driverNumber, RaceTrack raceTrack, double speedRate,
               BlockingQueue<TelemetryMessage> telemetry, Queue<RadioMessage> radio) {
        this.carId = carId;
        this.driverNumber = driverNumber;
        this.raceTrack = raceTrack;
        this.speedRate = speedRate;
        this.telemetry = Objects.requireNonNull(telemetry);
        this.radio = Objects.requireNonNull(radio);
    }

    /** Executed by whatever thread the owner of this car creates for it. */
    @Override
    public void run() {
        state = CarState.DRIVING;
        try {
            while (state == CarState.DRIVING) {
                this.possibleNextTiles = calculatePossibleNextTiles();
                nextTile = chooseNextTile();

                if (claimNextTileAndReleaseLast()) {
                    Thread.sleep(calculateSleepTime());
                    sendTelemetry();
                    readRadio();
                }

                // The pit opportunity is at the start/finish line. TODO: Define pit entry of the real track.
                if (pitRequested){
                    pitStop();
                }
            }
            state = CarState.FINISHED;
        } catch (InterruptedException e) {
            state = CarState.STOPPED;
            Thread.currentThread().interrupt(); // keep the interrupt flag
        } finally {
            lastTile.releaseTile(getCarId()); // never leave a tile occupied
        }
    }

    private long calculateSleepTime() {
        long sleepTime = 0L;
        // TODO: calculate sleeptime from speedRate of car and speedRate of tile
        return sleepTime;
    }

    private ArrayList<Tile> calculatePossibleNextTiles() {
        ArrayList<Tile> calculatedTiles = new ArrayList<>();
        // TODO: find current tile in race track list and put next tiles in new list
        return calculatedTiles;
    }

    private Tile chooseNextTile() {
        // TODO: maybe some smarter algorithm
        for (Tile tile : possibleNextTiles) {
            if (!tile.isOccupied()) {
                return tile;
            }
        }
        return possibleNextTiles.getFirst();   // none looks free, try anyway
    }

    private boolean claimNextTileAndReleaseLast() throws InterruptedException
    {
        if (nextTile.tryOccupy(getCarId())) { // next tile has been occupied
            // release last tile
            lastTile.releaseTile(getCarId());

            lastTile = nextTile;
            nextTile = null;

            // simulate tire wear as pit stop indicator
            tireWear = Math.min(1.0, tireWear + TIRE_WEAR_PER_SEGMENT);

            // return true because moving one tile forward was successful
            return true;
        }
        // return false because next tile could not be occupied
        return false;
    }

    /** Communication: car -> team. */
    private void sendTelemetry() {
        telemetry.offer(new TelemetryMessage(carId, tireWear, pitStops));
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
}