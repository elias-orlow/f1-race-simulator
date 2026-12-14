package de.f1simulation.model.track;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RaceTrack {
    private final List<Segment> track;

    public RaceTrack(ArrayList<Segment> track) {
        this.track = verifyAndAllocate(track);
    }

    public List<Segment> getSegments() {
        return track;
    }

    public Segment getSegment(int index) {
        return track.get(index);
    }

    public Segment getNextSegment(int currentIndex) {
        return track.get((currentIndex + 1) % track.size());
    }

    public int getSegmentCount() {
        return track.size();
    }

    private List<Segment> verifyAndAllocate(ArrayList<Segment> track) {
        Objects.requireNonNull(track);

        if (track.isEmpty()) {
            throw new IllegalArgumentException("The track is invalid!");
        }
        return List.copyOf(track);
    }
}
