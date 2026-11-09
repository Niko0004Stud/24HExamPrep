package org._4hexamtryone;

import java.time.LocalDateTime;

public record SensorDataIn(String readingId,
                           String sensorId,
                           SensorLocationIn sensorLocation,
                           Double estimatedDistanceToEpicenterKm,
                           Double estimatedMagnitude,
                           LocalDateTime recordedAt) {
}
