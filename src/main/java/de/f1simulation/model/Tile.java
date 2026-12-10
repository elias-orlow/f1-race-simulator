package de.f1simulation.model;

import java.util.UUID;
import java.util.concurrent.Semaphore;

public class Tile
{
    //Does a Car occupy this Tile?
    private final Semaphore space = new Semaphore(1, true);
    //Unique identifier for the Tile
    private final UUID uuid;

    public Tile()
    {
        this.uuid = UUID.randomUUID();
    }

    //Todo: Make sure that the Method that uses closeTile() and openTile() is safe against InterrupetExceptions, otherwise permits may disappear
    public void closeTile() throws InterruptedException
    {
        space.acquire();
    }

    //Todo: Make sure that the Method that uses closeTile() and openTile() is safe against InterrupetExceptions, otherwise permits may disappear
    public void openTile() throws InterruptedException
    {
        space.release();
    }


    public UUID getUUID()
    {
        return this.uuid;
    }
}
