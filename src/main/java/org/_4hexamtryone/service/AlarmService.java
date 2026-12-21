package org._4hexamtryone.service;

import org._4hexamtryone.mapper.AlarmMapper;
import org._4hexamtryone.record.AlarmResponse;
import org._4hexamtryone.repository.AlarmRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlarmService {

    private final AlarmRepository alarmRepository;

    public AlarmService(AlarmRepository alarmRepository){
        this.alarmRepository = alarmRepository;
    }

    public List<AlarmResponse> getAllAlarms(){
        return alarmRepository
                .findAll()
                .stream()
                .map(AlarmMapper::alarmToResponse)
                .toList();
    }
}
