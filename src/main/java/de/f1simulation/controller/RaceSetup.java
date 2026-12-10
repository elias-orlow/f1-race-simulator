package de.f1simulation.controller;

public record RaceSetup (Track track, int carCount) {

    public enum Track {
        MONACO,
        BARCELONA,
        LAS_VEGAS
    }

}
