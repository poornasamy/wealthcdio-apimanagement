package com.wealthcdio.trafficlight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrafficLightTest {

    @Test
    void newTrafficLight_startsAtRed() {
        TrafficLight light = new TrafficLight(Direction.NORTH_SOUTH);
        assertEquals(LightColor.RED, light.getCurrentColor());
    }

    @Test
    void transition_fromRedToGreen() {
        TrafficLight light = new TrafficLight(Direction.NORTH_SOUTH);
        light.transitionTo(LightColor.GREEN);
        assertEquals(LightColor.GREEN, light.getCurrentColor());
    }

    @Test
    void transition_recordsHistory() {
        TrafficLight light = new TrafficLight(Direction.NORTH_SOUTH);
        light.transitionTo(LightColor.GREEN);
        light.transitionTo(LightColor.YELLOW);
        
        assertEquals(3, light.getHistory().size()); // RED (initial), GREEN, YELLOW
    }

    @Test
    void getDirection_returnsCorrectDirection() {
        TrafficLight light = new TrafficLight(Direction.EAST_WEST);
        assertEquals(Direction.EAST_WEST, light.getDirection());
    }
}
