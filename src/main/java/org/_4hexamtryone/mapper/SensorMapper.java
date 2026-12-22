package org._4hexamtryone.mapper;

import org._4hexamtryone.model.SeismicReading;
import org._4hexamtryone.model.SensorLocation;
import org._4hexamtryone.record.SeismicReadingRequest;
import org._4hexamtryone.record.SeismicReadingResponse;
import org._4hexamtryone.record.SensorLocationResponse;

public class SensorMapper {

    public static SeismicReading toModel(SeismicReadingRequest reading){
        return new SeismicReading(
                reading.readingId(),
                reading.sensorId(),
                new SensorLocation(reading.sensorLocation().latitude(), reading.sensorLocation().longitude()),
                reading.estimatedDistanceToEpicenterKm(),
                reading.estimatedMagnitude(),
                reading.recordedAt()
        );
    }


    public static SeismicReadingResponse toDto(SeismicReading reading){
        return new SeismicReadingResponse(
                reading.getId(),
                reading.getReadingId(),
                reading.getSensorId(),
                new SensorLocationResponse(reading.getLocation().getLatitude(), reading.getLocation().getLongitude()),
                reading.getEstimatedDistanceToEpicenterKm(),
                reading.getEstimatedMagnitude(),
                reading.getRecordedAt()
        );
    }
}
