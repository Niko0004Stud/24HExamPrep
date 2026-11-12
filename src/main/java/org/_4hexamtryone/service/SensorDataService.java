package org._4hexamtryone.service;

import jakarta.transaction.Transactional;
import org._4hexamtryone.mapper.SensorMapper;
import org._4hexamtryone.model.*;
import org._4hexamtryone.record.SensorDataIn;
import org._4hexamtryone.repository.AlarmRepository;
import org._4hexamtryone.repository.SensorDataEventRepository;
import org._4hexamtryone.record.Location;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class SensorDataService {

    private final SensorDataEventRepository sensorDataEventRepository;
    private final AlarmRepository alarmRepository;

    public SensorDataService(SensorDataEventRepository sensorDataEventRepository, AlarmRepository alarmRepository){
        this.sensorDataEventRepository = sensorDataEventRepository;
        this.alarmRepository = alarmRepository;
    }

    public void handleIncomingSensorData(List<SensorDataIn> sensorDataEventIn){
        SensorDataEvent sensorDataEvent = SensorMapper.sensorDataToModel(sensorDataEventIn);

        if(sensorDataEvent.getDataCount()==3){
            Location epicenterLocation = estimate(getLocationWithDistanceList(sensorDataEventIn));
            EpicenterLocation epicenter = SensorMapper.epicenterToModel(epicenterLocation);
            alarmRepository.save(new Alarm(
                    AlarmStatus.UNDER_REVIEW,
                    epicenter,
                    getAverageMagnitude(sensorDataEventIn),
                    sensorDataEvent));
        } else {
            sensorDataEventRepository.save(sensorDataEvent);
        }
    }

    public Double getAverageMagnitude(List<SensorDataIn> sensorDataEventIn){
        Double magnitude = 0.0;
        for(SensorDataIn s : sensorDataEventIn){
            magnitude+=s.estimatedMagnitude();
        }
        return magnitude/3.0;
    }

    public List<LocationWithDistance> getLocationWithDistanceList(List<SensorDataIn> sensorDataEventIn){
        ArrayList<LocationWithDistance> locationWithDistanceList = new ArrayList<>();

        for(SensorDataIn s : sensorDataEventIn){
            locationWithDistanceList.add(
                    new LocationWithDistance(new Location(
                                    s.sensorLocation().latitude(),
                                    s.sensorLocation().longitude()),
                            s.estimatedDistanceToEpicenterKm()));
        }
        return locationWithDistanceList;
    }

    public Location estimate(List<LocationWithDistance> measurements) {
        if (measurements.size() < 3) {
            throw new IllegalArgumentException(
                    "Der skal være mindst tre målinger."
            );
        }

        Location ref = measurements.getFirst().location();

        double refLatRad = Math.toRadians(ref.latitude());
        double refLonRad = Math.toRadians(ref.longitude());

        double earthRadius = 6371.00; // KM

        double[] x = new double[3];
        double[] y = new double[3];
        double[] d = new double[3];

        for (int i = 0; i < 3; i++) {
            Location loc = measurements.get(i).location();

            double latRad = Math.toRadians(loc.latitude());
            double lonRad = Math.toRadians(loc.longitude());

            x[i] = earthRadius * (lonRad - refLonRad) * Math.cos(refLatRad);
            y[i] = earthRadius * (latRad - refLatRad);
            d[i] = measurements.get(i).distance(); // km
        }

        double A = 2 * (x[1] - x[0]);
        double B = 2 * (y[1] - y[0]);
        double C = d[0] * d[0] - d[1] * d[1] - x[0] * x[0] + x[1] * x[1]
                - y[0] * y[0] + y[1] * y[1];

        double D = 2 * (x[2] - x[1]);
        double E = 2 * (y[2] - y[1]);
        double F = d[1] * d[1] - d[2] * d[2] - x[1] * x[1] + x[2] * x[2]
                - y[1] * y[1] + y[2] * y[2];

        double denominator = A * E - B * D;

        if (Math.abs(denominator) < 1e-12) {
            throw new IllegalArgumentException(
                    "Målepunkterne giver ingen stabil løsning."
            );
        }

        double epicenterX = (C * E - B * F) / denominator;
        double epicenterY = (A * F - C * D) / denominator;

        double epicenterLatRad = refLatRad + epicenterY / earthRadius;
        double epicenterLonRad = refLonRad + epicenterX / (earthRadius *
                Math.cos(refLatRad));

        return new Location(
                Math.toDegrees(epicenterLatRad),
                Math.toDegrees(epicenterLonRad)
        );
    }
    public record LocationWithDistance(Location location, double distance) {}
}
