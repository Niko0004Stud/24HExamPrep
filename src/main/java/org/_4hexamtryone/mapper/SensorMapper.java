package org._4hexamtryone.mapper;

import org._4hexamtryone.model.SensorData;
import org._4hexamtryone.model.SensorDataEvent;
import org._4hexamtryone.model.SensorLocation;
import org._4hexamtryone.record.SensorDataIn;

import java.util.ArrayList;
import java.util.List;

public class SensorMapper {

    public static SensorDataEvent sensorDataToModel(List<SensorDataIn> sensorDataEventIn){
        SensorDataEvent sensorDataEvent;
        List<SensorData> dataList = new ArrayList<>();
        for(SensorDataIn s : sensorDataEventIn){
            dataList.add(new SensorData(
                    s.readingId(), s.sensorId(),
                    new SensorLocation(s.sensorLocation().latitude(),
                            s.sensorLocation().longitude()),
                    s.estimatedDistanceToEpicenterKm(),
                    s.estimatedMagnitude(),
                    s.recordedAt()
            ));
        }
        return sensorDataEvent = new SensorDataEvent(dataList);
    }
}
