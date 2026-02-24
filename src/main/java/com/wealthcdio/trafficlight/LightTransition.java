package com.wealthcdio.trafficlight;

import java.time.Instant;

public record LightTransition(Direction direction, LightColor color, Instant timestamp) {
}
