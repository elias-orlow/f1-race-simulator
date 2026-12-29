package de.f1simulation.model.track;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Segment {

    private static final int MAX_TILE_COUNT = 10;

    // UI variables - geometric properties
    private final int length;
    private final double angle;

    // No need of CopyOnWriteArrayList because the list stay unchangeable during the race
    private final List<Tile> tiles;


    public Segment(ArrayList<Tile> tiles, int length, double angle) {
        this.tiles = verifyAndAllocate(tiles);

        if (length <= 0) {
            throw new IllegalArgumentException(
                    "Segment length must be positive"
            );
        }

        if (!Double.isFinite(angle)) {
            throw new IllegalArgumentException(
                    "Invalid segment angle"
            );
        }

        this.length = length;
        this.angle = angle;
    }

    public List<Tile> getTiles() {
        return tiles;
    }

    public Tile getTile(int index) {
        return tiles.get(index);
    }

    public int getLaneCount() {
        return tiles.size();
    }

    public int getLength() {
        return length;
    }

    public double getAngle() {
        return angle;
    }

    private List<Tile> verifyAndAllocate(ArrayList<Tile> tiles) {
        Objects.requireNonNull(tiles);

        if (tiles.isEmpty() || tiles.size() > MAX_TILE_COUNT) {
            throw new IllegalArgumentException("The number of tiles is invalid!");
        }
        return List.copyOf(tiles);
    }


}
