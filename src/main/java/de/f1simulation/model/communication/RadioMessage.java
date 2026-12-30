package de.f1simulation.model.communication;

/**
 * Radio message from the team to the car.
 * @param command
 */
public record RadioMessage(Command command)
{
    public enum Command {
        /** "Box, box": come into the pit at the next opportunity. */
        BOX_NEXT_OPPORTUNITY
    }
}
