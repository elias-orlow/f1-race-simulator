package de.f1simulation.model;

/**
 * Message "car X has completed lap N". Sent from the car thread to the team thread.
 * <p>
 * A record is immutable: after the car has put it into the queue nobody can change
 * it anymore, so both threads can use it without any further synchronization.
 */
public record LapEvent(String carName, int lap, long lapTimeMs) {
}
