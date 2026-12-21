package org._4hexamtryone.repository;

import org._4hexamtryone.model.SeismicAlarm;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlarmRepository extends JpaRepository<SeismicAlarm, Long> {
}
