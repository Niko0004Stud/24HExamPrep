package org._4hexamtryone.repository;

import org._4hexamtryone.model.SeismicReading;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorRepository extends JpaRepository<SeismicReading, Long> {
}
