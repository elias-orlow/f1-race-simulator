package de.f1simulation.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the certain race simulation.
 */
public class RaceController {

    private final List<Thread> carThreads = new ArrayList<>();
    private final Map<Integer, Thread> cars = new HashMap<>();

    private RaceSetup currentSetup;

    public void prepareRace(RaceSetup setup) {

        if (setup.track() == null ||
                setup.carCount() < 1 ||
                setup.carCount() > 24) {

            throw new IllegalArgumentException(
                    "Invalid race configuration"
            );
        }

        this.currentSetup = setup;

        System.out.println("Race configured:");
        System.out.println("Track: " + setup.track());
        System.out.println("Cars: " + setup.carCount());

        // TODO: Initialize race model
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
