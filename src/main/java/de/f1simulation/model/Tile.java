package de.f1simulation.model;

import java.util.concurrent.Semaphore;

public class Tile
{
    //Wir gehen davon aus das ein Tile mindestens 6m lang ist und mindestens 2m breit ist. Das innere Tile in einer Kurve ist immer so gross.

    //Does a Car occupy this Tile?
    Semaphore space = new Semaphore(1, true);

    //Orientation of the Tile, 0 = leftToRight, 1-179 = curveToLeft, 180 = rightToLeft, 181-359 = curveToRight
    int orientation;
    int width;
    int lengthInside;

    public Tile(int orientation, int width, int lengthInside)
    {
        this.orientation = orientation;
        this.width = width;
        this.lengthInside = lengthInside;
    }
}
