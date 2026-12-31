public package com.demo.upimesh.model;

public record DeviceMetrics(
        int batteryLevel,
        int signalStrengthDbm,
        double forwardingSuccessRate,
        int forwardingFailures,
        double averageLatencyMs,
        boolean available) {
}
 {
    
}
