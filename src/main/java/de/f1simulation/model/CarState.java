package de.f1simulation.model;

/** What the car is currently doing. Written by the car thread only. */
public enum CarState
{
    NOT_STARTED,
    DRIVING,
    IN_PIT,
    FINISHED, // all laps driven
    STOPPED // aborted from outside
}
