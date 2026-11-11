package org._4hexamtryone.service;

import jakarta.transaction.Transactional;
import org._4hexamtryone.model.Alert;
import org._4hexamtryone.model.LocationClass;
import org._4hexamtryone.model.SensorData;
import org._4hexamtryone.model.Status;
import org._4hexamtryone.record.SensorDataIn;
import org._4hexamtryone.repository.AlertRepository;
import org._4hexamtryone.repository.SensorDataRepository;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class SensorDataService {

    private final SensorDataRepository sensorDataRepository;
    private final AlertRepository alertRepository;

    public SensorDataService(SensorDataRepository sensorDataRepository, AlertRepository alertRepository){
        this.sensorDataRepository = sensorDataRepository;
        this.alertRepository = alertRepository;
    }

    public void verifyQuake(List<SensorDataIn> sensorReadings){
        if(sensorReadings.size()==3){
            createAlert(sensorReadings);
        }
        for(SensorDataIn s: sensorReadings){
            saveSensorData(s);
        }
    }

    public void createAlert(List<SensorDataIn> sensorReadings){
        List<LocationWithDistance> measure = new ArrayList<>();
        Double magnitude = 0.0;
        for(SensorDataIn s : sensorReadings){
            magnitude+=s.estimatedMagnitude();
            Location location = new Location(s.sensorLocation().latitude(), s.sensorLocation().longitude());
            LocationWithDistance locationWithDistance = new LocationWithDistance(location, s.estimatedDistanceToEpicenterKm());
            measure.add(locationWithDistance);
        }
        magnitude/=3.0;
        Location location = estimate(measure);
        LocationClass locationClass = new LocationClass(location.latitude, location.longitude);
        Alert alert = new Alert(Status.UNDER_REVIEW, locationClass, magnitude);
        alertRepository.save(alert);

    }

    public void saveSensorData(SensorDataIn sensorDataIn){
        LocationClass location = new LocationClass(sensorDataIn.sensorLocation().latitude(), sensorDataIn.sensorLocation().longitude());
        SensorData sensorData = new SensorData(
                sensorDataIn.readingId(),
                sensorDataIn.sensorId(),
                location,
                sensorDataIn.estimatedDistanceToEpicenterKm(),
                sensorDataIn.estimatedMagnitude(),
                sensorDataIn.recordedAt()
                );
        sensorDataRepository.save(sensorData);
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

    public record Location(double latitude, double longitude) {}
    public record LocationWithDistance(Location location, double distance) {}

}
