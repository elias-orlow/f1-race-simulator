package de.f1simulation.model.mockups;

import java.util.ArrayList;

public class MockRacetrack {
    private ArrayList<MockSegment> track;

    public MockRacetrack(ArrayList<MockSegment> track) {
        this.track = track;
    }

    public ArrayList<MockSegment> getTrack() {
        return track;
    }
}
