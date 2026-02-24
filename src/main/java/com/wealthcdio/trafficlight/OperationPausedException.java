package com.wealthcdio.trafficlight;

public class OperationPausedException extends RuntimeException {
    public OperationPausedException(String message) {
        super(message);
    }
}
