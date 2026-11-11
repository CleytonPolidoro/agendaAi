package com.polidoro.agendaai.entities.dto;

import com.polidoro.agendaai.entities.Schedule;
import com.polidoro.agendaai.entities.User;

import java.util.ArrayList;
import java.util.List;

public class UserDTO {

    private Long id;
    private String name;
    private String email;
    private String phone;

    List<ScheduleDTO> schedules = new ArrayList<>();

    public UserDTO() {
    }

    public UserDTO(User entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.email = entity.getUsername();
        this.phone = entity.getPhone();
    }

    public UserDTO(User entity, List<Schedule> schedule) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.email = entity.getUsername();
        this.phone = entity.getPhone();
        this.schedules = schedule.stream().map(x -> new ScheduleDTO(x)).toList();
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

    public String getEmail() {
        return email;
    }

    public List<ScheduleDTO> getSchedules() {
        return schedules;
    }
}
