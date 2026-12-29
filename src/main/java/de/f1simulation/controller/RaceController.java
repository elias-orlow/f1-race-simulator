package de.f1simulation.controller;

import de.f1simulation.config.SetupConstants;
import de.f1simulation.model.RaceSetup;
import de.f1simulation.model.factory.RaceTrackFactory;
import de.f1simulation.model.track.RaceTrack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the certain race simulation.
 */
public class RaceController {

    private RaceTrack raceTrack;

    private final List<Thread> carThreads = new ArrayList<>();
    private final Map<Integer, Thread> cars = new HashMap<>();

    public void prepareRace(RaceSetup setup) {

        if (setup.track() == null ||
                setup.carCount() < SetupConstants.MIN_CAR_NUMBER ||
                setup.carCount() > SetupConstants.MAX_CAR_NUMBER) {

            throw new IllegalArgumentException(
                    SetupConstants.INVALID_SETUP_MESSAGE
            );
        }


        System.out.println("Race configured:");
        System.out.println("Track: " + setup.track());
        System.out.println("Cars: " + setup.carCount());

        raceTrack = chooseRaceTrack(setup.track());

        System.out.println(raceTrack.getSegments().toArray().length);
    }

    private RaceTrack chooseRaceTrack(RaceSetup.Track currentTrack){
        switch (currentTrack){
            case MONACO -> {
                return RaceTrackFactory.createTrackOne();
            }
            case BARCELONA -> {
                return RaceTrackFactory.createTrackTwo();
            }
            default -> throw new IllegalArgumentException("The selected track does not exist.");
        }
    }

    public RaceTrack getRaceTrack() {
        return raceTrack;
    }

    public void startRace(){
        // TODO: Initialize and start simulation threads
    }

    public void stopRace(){
        // TODO: Stop simulation threads
    }

    public void resetRace(){
        // TODO: Reset simulation
    }

}
