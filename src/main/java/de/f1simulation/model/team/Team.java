package de.f1simulation.model.team;

import de.f1simulation.model.communication.RadioMessage;
import de.f1simulation.model.communication.TelemetryMessage;

import java.util.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A racing team. Like the car it is only a Runnable, the owner creates its thread.
 * The team reads the telemetry of all its cars from one queue (blocking, that means
 * the thread sleeps while the queue is empty) and calls a car to the pit over
 * that car's own radio queue.
 */
public class Team implements Runnable {

    private final String name;
    private final BlockingQueue<TelemetryMessage> telemetry;
    private final double wearLimit;

    /** One radio queue per car, so a message cannot reach the wrong car. Filled
     * before the race.
     */
    private final Map<UUID, Queue<RadioMessage>> radios = new ConcurrentHashMap<>();

    /** Cars that have been called to the pit and have not yet stopped (value: pit stops at call time).
     * Only the team thread uses this map (thread confinement), so it needs no synchronization.
     */
    private final Map<UUID, Integer> calledAtPitStops = new HashMap<>();

    // Written by the team thread
    private final AtomicInteger telemetryReceived = new AtomicInteger();
    private final AtomicInteger boxCallsSent = new AtomicInteger();

    public Team(String name, BlockingQueue<TelemetryMessage> telemetry, double wearLimit) {
        this.name = name;
        this.telemetry = telemetry;
        this.wearLimit = wearLimit;
    }

    /** Connects a car's radio queue. Call before the team thread is started. */
    public void registerCar(UUID carId, Queue<RadioMessage> radio) {
        radios.put(carId, radio);
    }

    @Override
    public void run() {
        try {
            while (true) {
                // COMMUNICATION: sleeps here until a car has written telemetry
                TelemetryMessage message = telemetry.take();
                handle(message);
                telemetryReceived.incrementAndGet();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();   // interrupt = end of the race, leave the loop
        }
    }

    private void handle(TelemetryMessage message) {
        Queue<RadioMessage> radio = radios.get(message.carId());
        if (radio == null) {
            return;
        }

        Integer calledAt = calledAtPitStops.get(message.carId());
        if (calledAt != null) {
            if (message.pitStops() <= calledAt) {
                return; // already called, the car has not stopped yet
            }
            calledAtPitStops.remove(message.carId()); // the stop has happened
        }

        if (message.tireWear() >= wearLimit) {
            // COMMUNICATION: radio to this car, never waits
            radio.offer(new RadioMessage(RadioMessage.Command.BOX_NEXT_OPPORTUNITY));
            calledAtPitStops.put(message.carId(), message.pitStops());
            boxCallsSent.incrementAndGet();
        }
    }

    public String getName() { return name; }
    public int getTelemetryReceived() { return telemetryReceived.get(); }
    public int getBoxCallsSent() { return boxCallsSent.get(); }

}