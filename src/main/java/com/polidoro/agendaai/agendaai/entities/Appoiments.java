package com.polidoro.agendaai.agendaai.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_appoiments")
public class Appoiments {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;
    private LocalDateTime dateTime;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private User client;

    public Appoiments(Long id, LocalDateTime dateTime, User client) {
        Id = id;
        this.dateTime = dateTime;
        this.client = client;
    }

    public Appoiments() {
    }

    public void setClient(User client) {
        this.client = client;
    }

    public User getClient() {
        return client;
    }

    public Long getId() {
        return Id;
    }

    public void setId(Long id) {
        Id = id;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
