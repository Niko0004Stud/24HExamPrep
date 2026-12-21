package org._4hexamtryone;

import java.time.LocalDateTime;

public record SeismicReadingRequest(
        String readingId,
        String sensorId,
        SensorLocationRequest location,
        Double estimatedDistanceToEpicenterKm,
        Double estimatedMagnitude,
        LocalDateTime recordedAt) {
}
