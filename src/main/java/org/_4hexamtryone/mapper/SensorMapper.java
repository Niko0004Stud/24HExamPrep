package org._4hexamtryone.mapper;

import org._4hexamtryone.model.SensorData;
import org._4hexamtryone.model.SensorInstance;
import org._4hexamtryone.model.SensorLocation;
import org._4hexamtryone.record.SensorDataIn;

public class SensorMapper {

    public static SensorData sensorDataToModel(SensorDataIn sensorDataIn){


        SensorInstance sensorInstance = new SensorInstance(sensorDataIn.sensorId());
        SensorLocation sensorLocation = new SensorLocation(sensorDataIn.sensorLocation().latitude(), sensorDataIn.sensorLocation().longitude());
        SensorData sensorData = new SensorData(
                sensorDataIn.readingId(),
                sensorInstance,
                sensorLocation,
                sensorDataIn.estimatedDistanceToEpicenterKm(),
                sensorDataIn.estimatedMagnitude(),
                sensorDataIn.recordedAt()
        );

        return null;
    }
}
