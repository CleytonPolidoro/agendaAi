package com.polidoro.agendaai.controllers;

import com.polidoro.agendaai.entities.dto.ScheduleDTO;
import com.polidoro.agendaai.services.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/schedule")
public class ScheduleController {

    @Autowired
    private ScheduleService service;

    @GetMapping
    @PreAuthorize("hasAnyAuthority('SCOPE_ADMIN')")
    public ResponseEntity<Page<ScheduleDTO>> findAll(
            @RequestParam(name= "name", defaultValue="") String name,
            Pageable pageable){
        Page<ScheduleDTO> result = service.findAll(pageable, name);
        return ResponseEntity.ok(result);
    }



}
