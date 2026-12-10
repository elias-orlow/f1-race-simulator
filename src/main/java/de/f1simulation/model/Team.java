package de.f1simulation.model;

import java.util.Map;
import java.util.OptionalLong;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A racing team. Like the car it is only a Runnable, the owner creates its thread.
 * The team thread sleeps while its inbox is empty and wakes up for every lap event.
 * It is the consumer of the queue that the cars write to.
 */
public class Team implements Runnable {

    private final String name;

    /** Same queue object that the cars of this team got. The team is the consumer. */
    private final BlockingQueue<LapEvent> inbox;

    // Written by the team thread, read by other threads (e.g. tests, later the GUI)
    private final Map<String, Long> bestLapMs = new ConcurrentHashMap<>();
    private final AtomicInteger eventsReceived = new AtomicInteger();

    public Team(String name, BlockingQueue<LapEvent> inbox) {
        this.name = name;
        this.inbox = inbox;
    }

    @Override
    public void run() {
        try {
            while (true) {
                // COMMUNICATION: sleeps here until a car has put an event into the queue
                LapEvent event = inbox.take();
                handle(event);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();   // interrupt = end of the race, leave the loop
        }
    }

    private void handle(LapEvent event) {
        bestLapMs.merge(event.carName(), event.lapTimeMs(), Math::min);
        eventsReceived.incrementAndGet();         // last: whoever sees the count also sees the data
    }

    public String getName() { return name; }
    public int getEventsReceived() { return eventsReceived.get(); }

    public OptionalLong getBestLapMs(String carName) {
        Long value = bestLapMs.get(carName);
        return value == null ? OptionalLong.empty() : OptionalLong.of(value);
    }
}