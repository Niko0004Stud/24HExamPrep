package org._4hexamtryone.record;

import org._4hexamtryone.model.AlarmStatus;

import java.util.List;

public record SeismicAlarmResponse(
        Long id,
        AlarmStatus status,
        EpicenterLocationResponse epicenter,
        Double averageMagnitude,
        List<SeismicReadingResponse> readings
) {
}
