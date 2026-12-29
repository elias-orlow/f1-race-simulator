package de.f1simulation.model.factory;

import de.f1simulation.model.track.Segment;
import de.f1simulation.model.track.Tile;

import java.util.ArrayList;

/**
 * FactoryClass for Segment implements the necessary logic for creating a Segment with the correct lane count and angle.
 */
public class SegmentFactory
{
    public Segment createSegment(int laneCount, double angle)
    {
        int length = 10; // TODO: as constant maybe?
        ArrayList<Tile> tiles = new ArrayList<>();

        for (int i = 0; i < laneCount; i++)
        {
            tiles.add(new Tile());
        }
        return new Segment(tiles, length, angle);
    }
}
