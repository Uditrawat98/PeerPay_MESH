public package com.demo.upimesh.model;

//record- allow to create immutable classes.
//Here java automatically creates constructor() and getters().
public record CandidateSnapshot(
        String deviceId,
        boolean hasInternet,
        int batteryLevel,
        int signalStrengthDbm,
        int queueSize,
        double forwardingSuccessRate,
        int forwardingFailures,
        double averageLatencyMs,
        int hopsToBridge,
        Double predictedProbability,
        boolean selected) {
}
/**
 * Snapshot of a candidate next-hop device's non-sensitive radio/health metrics
 * captured at the exact moment a routing decision was made.
 * Never contains payment details, VPAs, amounts, PINs, or ciphertext.
 */