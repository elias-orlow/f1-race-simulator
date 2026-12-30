package de.f1simulation.model.render;

import java.util.ArrayList;
import java.util.List;

import de.f1simulation.model.track.RaceTrack;
import de.f1simulation.model.track.Segment;

public class PointRacetrack {
    private ArrayList<PointSegment> pointTrack;

    public PointRacetrack(ArrayList<PointSegment> pointTrack) {
        this.pointTrack = pointTrack;
    }

    public ArrayList<PointSegment> getPointTrack() {
        return pointTrack;
    }

    public void updateCarTileState(RaceTrack newRacetrack) {
        List<Segment> newSegments = newRacetrack.getSegments();
        if (this.pointTrack.size() != newSegments.size()) {
            throw new IllegalArgumentException("Not Compatible Racetracks");
        }

        for (int i = 0; i < newSegments.size(); i++) {
            this.pointTrack.get(i).setTiles(newSegments.get(i).getTiles());
        }
    }

}
