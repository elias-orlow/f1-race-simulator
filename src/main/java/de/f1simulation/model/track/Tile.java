package de.f1simulation.model.track;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/**
 * Represent a single tile of a racetrack segment.
 * A tile can be occupied by at most one car at a time.
 */
public class Tile {

    // Protect the occupancy state against concurrent modifications.
    private final Semaphore mutex = new Semaphore(1, true);
    // Unique identifier of the car currently occupying this tile.
    private volatile UUID occupyingCarId;
    // Indicator/ratio how fast the car may drive (e. g. slower in curves)
    private final double speedRate;

    public Tile(double speedRate) {
        this.occupyingCarId = null;
        this.speedRate = speedRate;
    }

    /**
     * Attempts to reserve this tile for the specified car.
     * ---
     * The method does not wait for the tile to become available.
     * If the tile is occupied or the mutex cannot be acquired
     * immediately, the reservation fails.
     *
     * @param carID unique identifier of the requesting car
     * @return true if the reservation succeeds, otherwise false
     * @throws InterruptedException if the thread is interrupted
     * @throws NullPointerException if carId is null
     */
    public boolean tryOccupy(UUID carID) throws InterruptedException {
        Objects.requireNonNull(carID);
        // TODO: explain why?
        if (occupyingCarId != null) {
            return false;
        }

        if (!mutex.tryAcquire(0, TimeUnit.SECONDS)) {
            return false;
        }
        // TODO: interrupt before try block -> what will happen?
        try {
            if (occupyingCarId != null) {
                return false;
            }

            occupyingCarId = carID;
            return true;

        } finally {
            mutex.release();
        }


    }

    /**
     * Releases this tile if it is occupied by the specified car.
     * ---
     * The mutex is acquired uninterruptibly to allow resource
     * cleanup even when the calling thread has been interrupted,
     * for example during simulation shutdown.
     *
     * @param carID unique identifier of the releasing car
     * @throws IllegalStateException if the car does not occupy this tile
     * @throws NullPointerException if carId is null
     */
    public void releaseTile(UUID carID) {
        Objects.requireNonNull(carID);

        // ignores the interruption and continues blocking until a permit is available
        mutex.acquireUninterruptibly();

        try {
            if (!carID.equals(occupyingCarId)) {
                throw new IllegalStateException(
                        "The car does not occupy this tile"
                );
            }

            occupyingCarId = null;

        } finally {
            mutex.release();
        }
    }


    public boolean isOccupied() {
        return occupyingCarId != null;
    }


    public UUID getOccupyingCarId() {
        return this.occupyingCarId;
    }

    public double getSpeedRate ()
    {
        return speedRate;
    }
}
