package org._4hexamtryone.record;

import java.time.LocalDateTime;

public record SeismicReadingResponse(
        Long id,
        String readingId,
        String sensorId,
        SensorLocationResponse sensorLocation,
        Double estimatedDistanceToEpicenterKm,
        Double estimatedMagnitude,
        LocalDateTime recordedAt) {



}
