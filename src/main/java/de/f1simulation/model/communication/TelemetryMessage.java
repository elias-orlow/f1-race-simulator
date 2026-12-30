package de.f1simulation.model.communication;

import java.util.UUID;

/**
 * Telemetry data, sent from the car to the team.
 *
 * @param carId which car sent the message (a team has several cars)
 * @param lap laps completed so far
 * @param tireWear 0.0 (new) to 1.0 (worn out)
 * @param pitStops pit stops done so far, lets the team see that a requested stop has happened
 */
public record TelemetryMessage(UUID carId, int lap, double tireWear, int pitStops)
{
}
