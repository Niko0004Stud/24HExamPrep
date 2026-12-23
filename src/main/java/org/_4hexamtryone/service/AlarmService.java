package org._4hexamtryone.service;

import org._4hexamtryone.mapper.AlarmMapper;
import org._4hexamtryone.model.SeismicAlarm;
import org._4hexamtryone.record.SeismicAlarmResponse;
import org._4hexamtryone.repository.AlarmRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class AlarmService {

    private final AlarmRepository alarmRepository;

    public AlarmService(AlarmRepository alarmRepository) {
        this.alarmRepository = alarmRepository;
    }

    public SeismicAlarm createAlarm(SeismicAlarm alarm){
        return alarmRepository.save(alarm);
    }

    public List<SeismicAlarmResponse> getAllAlarms(){ // refacter: handle with optional
        List<SeismicAlarmResponse> responseList = new ArrayList<>();
        for (SeismicAlarm s : alarmRepository.findAll()){
            responseList.add(AlarmMapper.toDto(s));
        }
        return responseList;
    }
}
