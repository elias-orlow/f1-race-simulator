package de.f1simulation.model.mockups;

public class MockSegment {
    private float angle; // 0 means straight line, negative means left curve, positive means right curve
    private int length;
    private MockTile[] tiles;

    public MockSegment(float angle, MockTile[] tiles) {
        this.angle = angle;
        this.length = 10;
        this.tiles = tiles;
    }

    public float getAngle() {
        return angle;
    }

    public int getLength() {
        return length;
    }

    public MockTile[] getTiles() {
        return tiles;
    }

}
