package de.f1simulation.model;

import de.f1simulation.model.track.RaceTrack;

/**
 * Holds every value required to render any racetrack with the correct form,
 * offset, rotation, and scale (width, heigth).
 * 
 * @param track
 * @param xOffset
 * @param yOffset
 * @param rotationAngle
 * @param worldWidth
 * @param worldHeigth
 */
public record RaceTrackConfig(RaceTrack track, int xOffset, int yOffset, float rotationAngle, float worldWidth,
        float worldHeigth) {
}
