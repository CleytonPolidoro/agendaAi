package com.polidoro.agendaai.agendaai.controllers;

import com.polidoro.agendaai.agendaai.dto.ScheduleDTO;
import com.polidoro.agendaai.agendaai.entities.Schedule;
import com.polidoro.agendaai.agendaai.service.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleService service;

    @GetMapping
    public ResponseEntity<Page<ScheduleDTO>> findAll(
            @RequestParam(name= "name", defaultValue="") String name,
            Pageable pageable){
        Page<ScheduleDTO> result = service.findAll(pageable, name);
        return ResponseEntity.ok(result);
    }

}
