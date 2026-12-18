package de.f1simulation.model;

import java.util.ArrayList;

public class Segment
{
    private final int length;
    private final ArrayList<Tile> tiles;
    private final float angle;

    public Segment( float angle,  int length, ArrayList<Tile> tiles)
    {
        this.angle = angle;
        this.length = length;
        this.tiles = tiles;
    }


    public ArrayList<Tile> getTiles() {
        return tiles;
    }

    public float getAngle() {
        return angle;
    }
}
