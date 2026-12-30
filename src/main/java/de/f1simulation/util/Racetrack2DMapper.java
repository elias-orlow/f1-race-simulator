package de.f1simulation.util;

import java.util.ArrayList;
import java.util.List;

import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Vector2;

import de.f1simulation.controller.PointShifter;
import de.f1simulation.model.render.OrientedPoint2;
import de.f1simulation.model.render.PointRacetrack;
import de.f1simulation.model.render.PointSegment;
import de.f1simulation.model.track.RaceTrack;
import de.f1simulation.model.track.Segment;

/**
 * Can be used to map a list of mock-segments to a list of oriented 2D Points.
 */
public class Racetrack2DMapper {
    private static final float TILE_WIDTH = 3.0f;
    private static final float EXTRA_BORDER_OFFSET = 1.0f;
    private static final int MAX_TILE_NUMBER = 10; //TODO: flo - 3, jan - 6 => FLO: "So lange es gut aussieht ist mir das egal"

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

    public PointRacetrack mapTo2DPointRacetrack(RaceTrack racetrack) {
        List<Segment> track = racetrack.getSegments();
        ArrayList<PointSegment> pointTrack = calculateMiddleLine(track);
        // add left and right bounds as well as middle lanes for each segment
        addBoundsAndMiddleLanes(pointTrack);
        return new PointRacetrack(pointTrack);
    }

    private void addBoundsAndMiddleLanes(ArrayList<PointSegment> pointTrack) {
        for (int i = 0; i < pointTrack.size(); i++) {

            PointSegment ps = pointTrack.get(i);

            PointShifter shifter = new PointShifter(ps.getCenterPoints());

            // offset is half of a tile width
            float offset = TILE_WIDTH * (float) ps.getTileNum() / 2.0f;

            // calculate points for the car middle lanes
            ArrayList<ArrayList<OrientedPoint2>> lanes = ps.getCarMiddleLanes();
            int laneCount = lanes.size();
            if (laneCount < 1 || laneCount > MAX_TILE_NUMBER) {
                throw new IllegalStateException("Illegal tile number state.");
            }

            for (int laneIndex = 0; laneIndex < laneCount; laneIndex++) {
                // calculate where the middle lane should be
                float laneOffset = ((laneCount - 1) / 2.0f - laneIndex) * TILE_WIDTH;
                lanes.set(laneIndex, shifter.shiftPointsInList(laneOffset));
            }

            // calculate points for offset
            ps.setLeftBound(shifter.shiftPointsInList(offset + EXTRA_BORDER_OFFSET));
            ps.setRightBound(shifter.shiftPointsInList(-(offset + EXTRA_BORDER_OFFSET)));

            // create smooth transition between not matching segment transitions
            float desiredOffset;
            if (i == pointTrack.size() - 1) {
                desiredOffset = (pointTrack.getFirst().getTileNum() - ps.getTileNum()) * 0.5f * TILE_WIDTH;
            } else {
                desiredOffset = (pointTrack.get(i + 1).getTileNum() - ps.getTileNum()) * 0.5f * TILE_WIDTH;
            }
            PointShifter.shiftPointsToOffset(ps.getLeftBound(), 0.1f, desiredOffset);
            PointShifter.shiftPointsToOffset(ps.getRightBound(), 0.1f, -desiredOffset);
        }
    }

    private ArrayList<PointSegment> calculateMiddleLine(List<Segment> track) {
        // list of points, each one with an angle pointing towards the track direction
        ArrayList<PointSegment> segments = new ArrayList<PointSegment>();

        // these change within the loop (laufvariablen)
        float headingAngle = initAngle;

        // loop through the racetrack list
        for (int i = 0; i < track.size(); i++) {
            Segment s = track.get(i);
            PointSegment pointSegment = new PointSegment(s.getTiles());

            // get current position. The next point will start at this position and be
            // offset by a delta vector
            OrientedPoint2 currentPos;
            if (segments.isEmpty()) {
                currentPos = new OrientedPoint2(initXOffset, initYOffset, initAngle);
            } else if (i > 0) {
                currentPos = segments.get(i - 1).getCenterPoints().getLast();
            } else {
                throw new IllegalStateException();
            }

            // get current angle. The headingAngle will be updated each segment, because the
            // orientation changes
            float currentAngle = headingAngle;

            float segmentAngle = s.getAngle();
            int segmentLength = s.getLength();

            if (isLine(segmentAngle)) {
                float step = segmentLength / (float) pointResolution;

                for (int n = 1; n <= pointResolution; n++) {
                    float j = n * step;

                    Vector2 rotatedDeltaVec = calculatePointOnLine(currentAngle, j);
                    Vector2 tmpVec = currentPos.cpy().add(rotatedDeltaVec);
                    pointSegment.addCenterPoint(new OrientedPoint2(tmpVec, headingAngle));
                }
            } else {
                boolean isLeftCurve = isLeftCurve(s.getAngle());

                // here, the step is not a distance, but an angle
                segmentAngle = Math.abs(segmentAngle);
                float stepAngle = segmentAngle / (float) pointResolution;

                float r = (segmentLength * 360) / (2 * (float) Math.PI * segmentAngle);

                // loop through every step, which becomes one point between the segments
                for (int n = 1; n <= pointResolution; n++) {
                    // the actual angle used to calculate a single point
                    float pointAngle = n * stepAngle;
                    Vector2 rotatedDeltaVec = calculatePointOnCurve(currentAngle, pointAngle, r,
                            isLeftCurve);
                    Vector2 tmpVec = currentPos.cpy().add(rotatedDeltaVec);
                    pointSegment.addCenterPoint(new OrientedPoint2(tmpVec,
                            headingAngle + (isLeftCurve ? pointAngle : pointAngle * -1)));
                }
                // update headingAngle, because the direction changes with the curve
                headingAngle -= s.getAngle();
            }
            segments.add(pointSegment);
        }
        return segments;
    }

    private Vector2 calculatePointOnLine(float currentAngle, float j) {
        // determine the vector
        Vector2 deltaVec = new Vector2(j, 0);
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
