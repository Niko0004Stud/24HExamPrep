package org._4hexamtryone.controller;

import org._4hexamtryone.record.SeismicAlarmResponse;
import org._4hexamtryone.service.AlarmService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/seismic-alarm")
public class AlarmController {

    private final AlarmService alarmService;

    public AlarmController(AlarmService alarmService) {
        this.alarmService = alarmService;
    }

    @GetMapping
    public List<SeismicAlarmResponse> getAllSeismicAlarm(){
        return alarmService.getAllAlarms();
    }
}
