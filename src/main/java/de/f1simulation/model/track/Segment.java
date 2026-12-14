package de.f1simulation.model.track;

import java.util.ArrayList;

public class Segment {
    // UI variables (no use for racetrack)
    private final int length;
    private double angle;

    private final ArrayList<Tile> tiles; // TODO: CopyOnWriteArrayList?


    public Segment(ArrayList<Tile> tiles, int length, double angle) {
        this.tiles = verifyAndAllocate(tiles);
        this.length = length;
        this.angle = angle;
    }

    public ArrayList<Tile> getTiles() {
        return tiles;
    }

    public int getLength() {
        return length;
    }

    public double getAngle() {
        return angle;
    }

    private ArrayList<Tile> verifyAndAllocate(ArrayList<Tile> tile) {
        if (!tile.isEmpty() && tile.size() < 10) {
            return tile;
        }
        throw new IllegalArgumentException("The number of tiles is invalid!");
    }

    // TODO: question (do we need getTile(index), getLaneCount(), getFreeTiles() usw, if we can just use getTiles()?)

}
