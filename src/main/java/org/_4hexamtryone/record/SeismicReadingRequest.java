package org._4hexamtryone.record;

import java.time.LocalDateTime;

public record SeismicReadingRequest(
        String readingId,
        String sensorId,
        SensorLocationRequest sensorLocation,
        Double estimatedDistanceToEpicenterKm,
        Double estimatedMagnitude,
        LocalDateTime recordedAt) {
}
