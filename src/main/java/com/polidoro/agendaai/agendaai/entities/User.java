package com.polidoro.agendaai.agendaai.entities;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="tb_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private String name;
    private String phone;

    @OneToMany(mappedBy = "client")
    private List<Schedule> schedules = new ArrayList<>();

    public User() {
    }

    public User(Long id, String name, String phone, List<Schedule> schedules) {
        Id = id;
        this.name = name;
        this.phone = phone;
        this.schedules = schedules;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<Schedule> getschedules() {
        return schedules;
    }
}
