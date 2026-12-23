package org._4hexamtryone.mapper;

import org._4hexamtryone.model.SeismicAlarm;
import org._4hexamtryone.model.SeismicReading;
import org._4hexamtryone.record.EpicenterLocationResponse;
import org._4hexamtryone.record.SeismicAlarmResponse;
import org._4hexamtryone.record.SeismicReadingResponse;
import org._4hexamtryone.record.SensorLocationResponse;

import java.util.ArrayList;
import java.util.List;

public class AlarmMapper {

    public static SeismicAlarmResponse toDto(SeismicAlarm alarm){
        List<SeismicReadingResponse> readings = new ArrayList<>();
        for(SeismicReading r : alarm.getReadings()){
            readings.add(new SeismicReadingResponse(
                    r.getId(),
                    r.getReadingId(),
                    r.getSensorId(),
                    new SensorLocationResponse(r.getLocation().getLatitude(), r.getLocation().getLongitude()),
                    r.getEstimatedDistanceToEpicenterKm(),
                    r.getEstimatedMagnitude(),
                    r.getRecordedAt()
            ));
        }

        return new SeismicAlarmResponse(
                alarm.getId(),
                alarm.getStatus(),
                new EpicenterLocationResponse(
                        alarm.getEpicenter().getLatitude(), alarm.getMagnitude()
                ),
                alarm.getMagnitude(),
                readings
        );
    }
}
