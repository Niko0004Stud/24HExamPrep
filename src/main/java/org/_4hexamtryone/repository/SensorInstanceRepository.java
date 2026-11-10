package org._4hexamtryone.repository;

import org._4hexamtryone.model.SensorInstance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorInstanceRepository extends JpaRepository<SensorInstance, Long> {
    boolean findBySensorId(String s);
}
