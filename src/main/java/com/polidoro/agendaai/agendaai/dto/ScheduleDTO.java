package com.polidoro.agendaai.agendaai.dto;

import com.polidoro.agendaai.agendaai.entities.Schedule;
import com.polidoro.agendaai.agendaai.entities.User;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;

public class ScheduleDTO {
    private Long id;
    private String dayOfWeek;
    private String date;
    private String hour;

    private UserDTO client;

    public ScheduleDTO(Schedule entity) {
        this.id = entity.getId();
        this.dayOfWeek = entity.getDateTime().getDayOfWeek().getDisplayName(TextStyle.FULL, new Locale("pt", "BR"));
        this.date = entity.getDateTime().format(DateTimeFormatter.ofPattern("dd-MM-yyyy")).toString();
        this.hour = entity.getDateTime().format(DateTimeFormatter.ofPattern("hh:mm")).toString();
        this.client = new UserDTO(entity.getClient());
    }

    public ScheduleDTO() {
    }

    public Long getId() {
        return id;
    }

    public String getDayOfWeek() {
        return dayOfWeek;
    }

    public String getDate() {
        return date;
    }

    public String getHour() {
        return hour;
    }

    public UserDTO getClient() {
        return client;
    }
}
