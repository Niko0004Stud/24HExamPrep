package org._4hexamtryone.controller;

import org._4hexamtryone.record.SeismicReadingRequest;
import org._4hexamtryone.service.SensorService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class SensorController {

    private final SensorService sensorService;

    public SensorController(SensorService sensorService) {
        this.sensorService = sensorService;
    }

    @PostMapping("/sensor-data")
    void createReading(@RequestBody List<SeismicReadingRequest> event){
        sensorService.createReading(event);
    }
}