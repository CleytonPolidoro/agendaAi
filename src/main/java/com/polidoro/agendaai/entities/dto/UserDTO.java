package com.polidoro.agendaai.entities.dto;

import com.polidoro.agendaai.entities.User;

public class UserDTO {

    private Long id;
    private String name;
    private String phone;

    public UserDTO() {
    }

    public UserDTO(User entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.phone = entity.getPhone();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }
}
