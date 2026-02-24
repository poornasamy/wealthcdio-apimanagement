package com.wealthcdio.trafficlight;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TrafficLight {
    private final Direction direction;
    private LightColor currentColor;
    private final List<LightTransition> history;

    public TrafficLight(Direction direction) {
        this.direction = direction;
        this.currentColor = LightColor.RED;
        this.history = new ArrayList<>();
        recordTransition(LightColor.RED);
    }

    public void transitionTo(LightColor color) {
        this.currentColor = color;
        recordTransition(color);
    }

    private void recordTransition(LightColor color) {
        history.add(new LightTransition(direction, color, Instant.now()));
    }

    public LightColor getCurrentColor() {
        return currentColor;
    }

    public Direction getDirection() {
        return direction;
    }

    public List<LightTransition> getHistory() {
        return Collections.unmodifiableList(history);
    }
}
