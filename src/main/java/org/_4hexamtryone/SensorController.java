package org._4hexamtryone;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://host.docker.internal:8080")
@RestController
@RequestMapping("/api/sensor-data")
class SensorController {

    @PostMapping
    void postSensorData(@RequestBody List<SensorDataIn> sensorData){

    }
}
