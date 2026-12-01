package de.f1simulation.model;

/**
 * Is being used instead of the real racetrack-segment with tiles etc. because
 * its not yet implemented. then merging, it can just be swapped.
 */
public class MockSegment {
    private float angle; // 0 means straight line, negative means left curve, positive means right curve
    private int length;

    public MockSegment(float angle) {
        this.angle = angle;
        this.length = 10;
    }

    public float getAngle() {
        return angle;
    }

    public int getLength() {
        return length;
    }

}
