package de.f1simulation.Factory;

import de.f1simulation.model.Segment;
import de.f1simulation.model.Tile;

import java.util.ArrayList;

/**
 * FactoryClass for Segment implements the necessary logic for creating a Segment with the correct depth and angle.
 */
public class SegmentFactory
{
    public Segment createSegment(int depth, float angle)
    {
        int length = 10;
        ArrayList<Tile> tiles = new ArrayList<>();tiles = new ArrayList<>();

        for (int i = 0; i < depth; i++)
        {
            tiles.add(new Tile());
        }
        return new Segment(angle, length, tiles);
    }
}
