package de.f1simulation.model;

/**
 * Communication message from GUI to Controller.
 */
public record RaceSetup(Track track, int carCount) {

    public enum Track {
        MONACO,
        BARCELONA,
        LAS_VEGAS
    }

}
