package de.f1simulation.model.track;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Tile {
    //Does a Car occupy this Tile?
    private final Semaphore mutex = new Semaphore(1, true);
    //Unique identifier for occupying car
    private volatile UUID occupyingCarId;

    public Tile() {
        this.occupyingCarId = null;
    }


    public boolean tryOccupy(UUID carID) throws InterruptedException {
        Objects.requireNonNull(carID);

        if (occupyingCarId != null) {
            return false;
        }

        if (!mutex.tryAcquire(0, TimeUnit.SECONDS)) {
            return false;
        }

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
}
