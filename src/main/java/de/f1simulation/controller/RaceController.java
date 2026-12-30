package de.f1simulation.controller;

import de.f1simulation.config.ApplicationConstants;
import de.f1simulation.config.SetupConstants;
import de.f1simulation.model.RaceSetup;
import de.f1simulation.model.RaceTrackConfig;
import de.f1simulation.model.factory.RaceTrackFactory;
import de.f1simulation.model.render.PointRacetrack;
import de.f1simulation.model.track.RaceTrack;
import de.f1simulation.util.Racetrack2DMapper;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the certain race simulation.
 */
public class RaceController {

    private RaceTrack raceTrack;
    private PointRacetrack pointRaceTrack;
    private RaceTrackConfig raceTrackConfig;

    private final List<Thread> carThreads = new ArrayList<>();
    private final Map<Integer, Thread> cars = new HashMap<>();

    public void prepareRace(RaceSetup setup) {

        if (setup.track() == null ||
                setup.carCount() < SetupConstants.MIN_CAR_NUMBER ||
                setup.carCount() > SetupConstants.MAX_CAR_NUMBER) {

            throw new IllegalArgumentException(
                    SetupConstants.INVALID_SETUP_MESSAGE);
        }

        System.out.println("Race configured:");
        System.out.println("Track: " + setup.track());
        System.out.println("Cars: " + setup.carCount());

        this.raceTrackConfig = chooseRaceTrack(setup.track());
        this.raceTrack = raceTrackConfig.track();

        System.out.println(raceTrack.getSegments().toArray().length);

        // create racetrack data object that can be rendered on screen
        Racetrack2DMapper mapper2D = new Racetrack2DMapper(raceTrackConfig.xOffset(),
                raceTrackConfig.yOffset(), raceTrackConfig.rotationAngle(),
                ApplicationConstants.RESOLUTION);
        this.pointRaceTrack = mapper2D.mapTo2DPointRacetrack(raceTrack);
    }

    private RaceTrackConfig chooseRaceTrack(RaceSetup.Track currentTrack) {
        
        switch (currentTrack) { 
            case MONACO -> {
                return RaceTrackFactory.createTrackOneConfig();
            }
            case BARCELONA -> {
                return RaceTrackFactory.createTrackTwoConfig();
            }
            default -> throw new IllegalArgumentException("The selected track does not exist.");
        }
    }

    public RaceTrack getRaceTrack() {
        return this.raceTrack;
    }

    public PointRacetrack getPointRaceTrack() {
        return this.pointRaceTrack;
    }

    public RaceTrackConfig getRaceTrackConfig() {
        return this.raceTrackConfig;
    }

    public void startRace() {
        // TODO: Initialize and start simulation threads
    }

    public void stopRace() {
        // TODO: Stop simulation threads
    }

    public void resetRace() {
        // TODO: Reset simulation
    }

}
