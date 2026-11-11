package com.polidoro.agendaai.controllers;

import com.polidoro.agendaai.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users")
public class UserController {

    @Autowired
    private UserService service;

//    @PostMapping
//    public ResponseEntity<UserDTO> insert (@RequestBody UserDTO dto){
//
//        UserDTO result = service.insert(dto);
//
//        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(dto.getId()).toUri();
//        return ResponseEntity.created(uri).body(result);
//    }
}
