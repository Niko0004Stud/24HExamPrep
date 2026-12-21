package org._4hexamtryone.controller;

import org._4hexamtryone.record.AlarmResponse;
import org._4hexamtryone.service.AlarmService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/alarm")
public class AlarmController {
    private final AlarmService alarmService;

    public AlarmController(AlarmService alarmService){
        this.alarmService = alarmService;
    }

    @GetMapping("/show-all")
    public ResponseEntity<List<AlarmResponse>> getAllAlarms(){
        return ResponseEntity.ok(alarmService.getAllAlarms());
    }
}
