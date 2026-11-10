package com.polidoro.agendaai.agendaai.service;

import com.polidoro.agendaai.agendaai.dto.ScheduleDTO;
import com.polidoro.agendaai.agendaai.entities.Schedule;
import com.polidoro.agendaai.agendaai.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScheduleService {

    @Autowired
    private ScheduleRepository repository;

    @Transactional(readOnly = true)
    public Page<ScheduleDTO> findAll(Pageable pageable, String name){
        Page<Schedule> result = repository.searchByName(pageable, name);
        return result.map(x -> new ScheduleDTO(x));
    }
}
