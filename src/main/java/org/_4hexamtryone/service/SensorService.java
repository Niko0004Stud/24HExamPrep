package org._4hexamtryone.service;

import org._4hexamtryone.mapper.SensorMapper;
import org._4hexamtryone.model.AlarmStatus;
import org._4hexamtryone.model.EpicenterLocation;
import org._4hexamtryone.model.SeismicAlarm;
import org._4hexamtryone.model.SeismicReading;
import org._4hexamtryone.record.SeismicReadingRequest;
import org._4hexamtryone.record.SeismicReadingResponse;
import org._4hexamtryone.repository.AlarmRepository;
import org._4hexamtryone.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class SensorService {

    private final SensorRepository sensorRepository;
    private final AlarmRepository alarmRepository;
    private final AlarmService alarmService;

    public SensorService(SensorRepository sensorRepository, AlarmRepository alarmRepository, AlarmService alarmService){
        this.sensorRepository = sensorRepository;
        this.alarmRepository = alarmRepository;
        this.alarmService = alarmService;
    }

    public List<SeismicReadingResponse> getAllReadings(){
        List<SeismicReading> readings = sensorRepository.findAll();
        ArrayList<SeismicReadingResponse> response = new ArrayList<>();
        for(SeismicReading r : readings){
            response.add(SensorMapper.toDto(r));
        }
        return response;
    }

    public void createReading(List<SeismicReadingRequest> request){
        if(request.size() < 3){
            for(SeismicReadingRequest s : request){
                sensorRepository.save(
                        SensorMapper.toModel(s)
                );
            }
        } else {

            ArrayList<LocationWithDistance> measurements = new ArrayList<>();
            List<SeismicReading> seismicReadings = new ArrayList<>();
            Double magnitude = 0.0;
            for(SeismicReadingRequest s : request){
                magnitude += s.estimatedMagnitude();
                seismicReadings.add(SensorMapper.toModel(s));
                Location location = new Location(s.sensorLocation().latitude(), s.sensorLocation().longitude());
                LocationWithDistance locationWithDistance = new LocationWithDistance(location, s.estimatedDistanceToEpicenterKm());
                measurements.add(locationWithDistance);
            }
            Location location = estimate(measurements);
            EpicenterLocation epicenter = new EpicenterLocation(location.latitude, location.longitude);

            SeismicAlarm alarm = new SeismicAlarm(
                    AlarmStatus.UNDER_REVIEW,
                    epicenter,
                    magnitude,
                    seismicReadings
            );
            alarmService.createAlarm(alarm);
        }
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
    // Hvor der er anvendt følgende data beholdere
    public record Location(double latitude, double longitude) {}
    public record LocationWithDistance(Location location, double distance) {}
}
