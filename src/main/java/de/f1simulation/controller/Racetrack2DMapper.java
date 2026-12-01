package de.f1simulation.controller;

import java.util.ArrayList;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Vector2;

import de.f1simulation.model.MockSegment;
import de.f1simulation.model.OrientedPoint2;

/**
 * Can be used to map a list of mock-segments to a list of oriented 2D Points.
 */
public class Racetrack2DMapper {
    private int initXOffset;
    private int initYOffset;
    private float initAngle;
    private int pointResolution;

    public Racetrack2DMapper(int initXOffset, int initYOffset, float initAngle, int pointResolution) {
        this.initXOffset = initXOffset;
        this.initYOffset = initYOffset;
        this.initAngle = initAngle;
        this.pointResolution = pointResolution;
    }

    public ArrayList<OrientedPoint2> mapRacetrackTo2D(ArrayList<MockSegment> racetrack) {
        // list of points, each one with an angle pointing towards the track direction
        ArrayList<OrientedPoint2> positions = new ArrayList<OrientedPoint2>();

        OrientedPoint2 initialOffset = new OrientedPoint2(initXOffset, initYOffset, 0);
        positions.add(initialOffset);

        // these change within the loop (laufvariablen)
        float headingAngle = initAngle;
        int positionIndex = 0;

        // loop through the racetrack list
        for (MockSegment s : racetrack) {

            // get current position. The next point will start at this position and be
            // offset by a delta vector
            OrientedPoint2 currentPos = positions.get(positionIndex);

            // get current angle. The headingAngle will be updated each segment, because the
            // orientation changes
            float currentAngle = headingAngle;

            float segmentAngle = s.getAngle();
            int segmentLength = s.getLength();

            if (isLine(segmentAngle)) {
                float step = segmentLength / (float) pointResolution;

                for (int n = 1; n <= pointResolution; n++) {
                    float i = n * step;

                    Vector2 rotatedDeltaVec = calculatePointOnLine(currentAngle, i);
                    Vector2 tmpVec = currentPos.cpy().add(rotatedDeltaVec);
                    positions.add(new OrientedPoint2(tmpVec, headingAngle));
                    positionIndex++;
                }
            } else {
                boolean isLeftCurve = isLeftCurve(s.getAngle());

                // here, the step is not a distance, but an angle
                segmentAngle = Math.abs(segmentAngle);
                float stepAngle = segmentAngle / (float) pointResolution;

                float r = (segmentLength * 360) / (2 * (float) Math.PI * segmentAngle);

                // loop though every step, which becomes one point between the segments
                for (int n = 1; n <= pointResolution; n++) {
                    // the actual angle used to calculate a single point
                    float pointAngle = n * stepAngle;
                    Vector2 rotatedDeltaVec = calculatePointOnCurve(currentAngle, pointAngle, r,
                            isLeftCurve);
                    Vector2 tmpVec = currentPos.cpy().add(rotatedDeltaVec);
                    positions.add(new OrientedPoint2(tmpVec,
                            headingAngle + (isLeftCurve ? pointAngle : pointAngle * -1)));
                    positionIndex++;
                }
                // update headingAngle, because the direction changes with the curve
                headingAngle -= s.getAngle();
            }
        }
        return positions;
    }

    private Vector2 calculatePointOnLine(float currentAngle, float i) {
        // determine the vector
        Vector2 deltaVec = new Vector2(i, 0);
        // rotate around the current angle
        Matrix3 R = new Matrix3().setToRotation(currentAngle);
        return deltaVec.mul(R);
    }

    private boolean isLeftCurve(float segmentAngle) {
        return Float.valueOf(segmentAngle).compareTo(0.0f) < 0;
    }

    private boolean isLine(float segmentAngle) {
        return Float.valueOf(segmentAngle).compareTo(0.0f) == 0;
    }

    private Vector2 calculatePointOnCurve(float currentAngle, float pointAngle, float r, boolean isLeftCurve) {
        // calculating the point
        Vector2 rVec = new Vector2(0.0f, (isLeftCurve ? r : -1 * r));
        Vector2 deltaVec = rVec.add(new Vector2(
                MathUtils.sinDeg(pointAngle) * r,
                (isLeftCurve ? -1 : 1) * MathUtils.cosDeg(pointAngle) * r));

        // rotating the point around the current angle
        Matrix3 R = new Matrix3().setToRotation(currentAngle);
        return deltaVec.mul(R);
    }
}
