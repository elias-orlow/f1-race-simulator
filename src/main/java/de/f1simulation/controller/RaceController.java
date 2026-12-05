package de.f1simulation.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Manages the certain race simulation.
 */
public class RaceController {

    // TODO: private Race race;

    private final List<Thread> carThreads = new ArrayList<>();
    private final Map<Integer, Thread> cars = new HashMap<>();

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
