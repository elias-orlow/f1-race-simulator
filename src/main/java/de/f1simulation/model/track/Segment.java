package de.f1simulation.model.track;

import java.util.ArrayList;

public class Segment
{
    private final int length;
    private final ArrayList<Tile> tiles;
    private float angle;

    public Segment(int depth, float angle)
    {
        this.length = 10;
        this.angle = angle;
        this.tiles = new ArrayList<>();

        for (int i = 0; i < depth; i++)
        {
            this.tiles.add(new Tile());
        }
    }


}
