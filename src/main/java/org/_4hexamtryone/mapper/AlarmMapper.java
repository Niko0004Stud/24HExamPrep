package org._4hexamtryone.mapper;

import org._4hexamtryone.model.Alarm;
import org._4hexamtryone.record.AlarmResponse;

public class AlarmMapper {

    public static AlarmResponse alarmToResponse(Alarm alarm){
        return new AlarmResponse(alarm.getId(), alarm.getStatus(), alarm.getEpicenter(), alarm.getMagnitude());
    }
}
