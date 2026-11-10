package org._4hexamtryone.service;

import jakarta.transaction.Transactional;
import org._4hexamtryone.mapper.SensorMapper;
import org._4hexamtryone.model.SensorData;
import org._4hexamtryone.model.SensorInstance;
import org._4hexamtryone.model.SensorLocation;
import org._4hexamtryone.record.SensorDataIn;
import org._4hexamtryone.repository.SensorDataRepository;
import org._4hexamtryone.repository.SensorInstanceRepository;
import org._4hexamtryone.repository.SensorLocationRepository;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SensorDataService {

    private final SensorDataRepository sensorDataRepository;
    private final SensorLocationRepository sensorLocationRepository;
    private final SensorInstanceRepository sensorInstanceRepository;

    public SensorDataService(SensorDataRepository sensorDataRepository, SensorLocationRepository sensorLocationRepository, SensorInstanceRepository sensorInstanceRepository){
        this.sensorDataRepository = sensorDataRepository;
        this.sensorLocationRepository = sensorLocationRepository;
        this.sensorInstanceRepository = sensorInstanceRepository;
    }

    public void saveSensorData(SensorDataIn sensorDataIn){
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
    }
}
