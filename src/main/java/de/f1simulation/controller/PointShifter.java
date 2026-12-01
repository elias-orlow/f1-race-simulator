package de.f1simulation.controller;

import java.util.ArrayList;

import com.badlogic.gdx.math.Matrix3;
import com.badlogic.gdx.math.Vector2;

import de.f1simulation.model.OrientedPoint2;

/**
 * Can be used to shift all the point within a reference list of orientedpoint2
 * points perpendicular to their current tangent-angle. the tangent-angle is
 * described by the orientationAngle in each orientedpoint.
 */
public class PointShifter {
    private ArrayList<OrientedPoint2> reference;

    public PointShifter(ArrayList<OrientedPoint2> reference) {
        this.reference = reference;
    }

    public ArrayList<OrientedPoint2> shiftPointsInList(float perpendicularOffset) {
        ArrayList<OrientedPoint2> shifted = new ArrayList<OrientedPoint2>();

        for (OrientedPoint2 referencePoint : this.reference) {

            Vector2 deltaVec = new Vector2(0, perpendicularOffset);
            Matrix3 R = new Matrix3().setToRotation(referencePoint.getOrientationAngle());
            Vector2 rotatedDeltaVec = deltaVec.mul(R);
            Vector2 tmpVec = referencePoint.cpy().add(rotatedDeltaVec);
            shifted.add(new OrientedPoint2(tmpVec, referencePoint.getOrientationAngle()));
        }

        return shifted;
    }
}
