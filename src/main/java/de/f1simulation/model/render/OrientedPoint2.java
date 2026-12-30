package de.f1simulation.model.render;

import com.badlogic.gdx.math.Vector2;

/**
 * I know, a Point cannot have an orientation, because its just a single Point.
 * This Point ist just a regular Vector2, but it additionally stores information
 * about its direction ("tangent-angle") in the racetrack. This can be used to
 * calculate other points within the track, e.g. the left- and right bounds of
 * the track.
 */
public class OrientedPoint2 extends Vector2 {
    private float orientationAngle;

    public OrientedPoint2(float x, float y, float orientationAngle) {
        super(x, y);
        this.orientationAngle = orientationAngle;
    }

    public OrientedPoint2(Vector2 v, float orientationAngle) {
        super(v);
        this.orientationAngle = orientationAngle;
    }

    public float getOrientationAngle() {
        return orientationAngle;
    }
}
