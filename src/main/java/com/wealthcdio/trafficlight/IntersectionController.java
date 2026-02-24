package com.wealthcdio.trafficlight;

import java.util.*;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;

public class IntersectionController {
    private final Map<Direction, TrafficLight> lights;
    private final ReadWriteLock lock = new ReentrantReadWriteLock();
    private boolean paused = false;

    public IntersectionController() {
        this.lights = new EnumMap<>(Direction.class);
        for (Direction direction : Direction.values()) {
            lights.put(direction, new TrafficLight(direction));
        }
    }

    public void changeLight(Direction direction, LightColor color) {
        lock.writeLock().lock();
        try {
            if (paused) {
                throw new OperationPausedException("Cannot change lights while paused");
            }
            
            validateNoConflict(direction, color);
            lights.get(direction).transitionTo(color);
        } finally {
            lock.writeLock().unlock();
        }
    }

    private void validateNoConflict(Direction direction, LightColor newColor) {
        if (newColor != LightColor.GREEN) {
            return;
        }

        for (Map.Entry<Direction, TrafficLight> entry : lights.entrySet()) {
            if (entry.getKey() != direction && entry.getValue().getCurrentColor() == LightColor.GREEN) {
                throw new ConflictingDirectionException(
                    "Cannot set " + direction + " to GREEN while " + entry.getKey() + " is GREEN"
                );
            }
        }
    }

    public IntersectionState getState() {
        lock.readLock().lock();
        try {
            Map<Direction, LightColor> currentState = lights.entrySet().stream()
                .collect(Collectors.toMap(
                    Map.Entry::getKey,
                    e -> e.getValue().getCurrentColor()
                ));
            return new IntersectionState(currentState);
        } finally {
            lock.readLock().unlock();
        }
    }

    public List<LightTransition> getHistory() {
        lock.readLock().lock();
        try {
            return lights.values().stream()
                .flatMap(light -> light.getHistory().stream())
                .sorted(Comparator.comparing(LightTransition::timestamp))
                .collect(Collectors.toList());
        } finally {
            lock.readLock().unlock();
        }
    }

    public void pause() {
        lock.writeLock().lock();
        try {
            paused = true;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void resume() {
        lock.writeLock().lock();
        try {
            paused = false;
        } finally {
            lock.writeLock().unlock();
        }
    }

    public boolean isPaused() {
        lock.readLock().lock();
        try {
            return paused;
        } finally {
            lock.readLock().unlock();
        }
    }
}
