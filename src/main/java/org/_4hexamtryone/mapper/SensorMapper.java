package org._4hexamtryone.mapper;

import org._4hexamtryone.model.SeismicReading;
import org._4hexamtryone.model.SensorLocation;
import org._4hexamtryone.record.SeismicReadingRequest;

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
}
