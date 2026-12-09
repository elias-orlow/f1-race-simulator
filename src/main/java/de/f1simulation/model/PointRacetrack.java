package de.f1simulation.model;

import java.util.ArrayList;

import de.f1simulation.model.mockups.MockRacetrack;
import de.f1simulation.model.mockups.MockSegment;

public class PointRacetrack {
    private ArrayList<PointSegment> pointTrack;

    public PointRacetrack(ArrayList<PointSegment> pointTrack) {
        this.pointTrack = pointTrack;
    }

    public ArrayList<PointSegment> getPointTrack() {
        return pointTrack;
    }

    public void updateCarTileState(MockRacetrack newRacetrack) {
        ArrayList<MockSegment> newSegments = newRacetrack.getTrack();
        if (this.pointTrack.size() != newSegments.size()) {
            throw new IllegalArgumentException("Not Compatible Racetracks");
        }

        for (int i = 0; i < newSegments.size(); i++) {
            this.pointTrack.get(i).setTiles(newSegments.get(i).getTiles());
        }
    }

}
