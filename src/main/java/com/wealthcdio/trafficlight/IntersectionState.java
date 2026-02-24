package com.wealthcdio.trafficlight;

import java.util.Map;

public record IntersectionState(Map<Direction, LightColor> lights) {
    
    public LightColor getColorFor(Direction direction) {
        return lights.get(direction);
    }
}
