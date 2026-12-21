package org._4hexamtryone.record;

import org._4hexamtryone.model.AlarmStatus;
import org._4hexamtryone.model.EpicenterLocation;

public record AlarmResponse(
        Long id,
        AlarmStatus alarmStatus,
        EpicenterLocation epicenterLocation,
        Double magnitude) {
}
