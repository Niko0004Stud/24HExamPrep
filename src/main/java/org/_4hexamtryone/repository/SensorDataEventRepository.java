package org._4hexamtryone.repository;

import org._4hexamtryone.model.SensorDataEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorDataEventRepository extends JpaRepository<SensorDataEvent, Long> {
}
