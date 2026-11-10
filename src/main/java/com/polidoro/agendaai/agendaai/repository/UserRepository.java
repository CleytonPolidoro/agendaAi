package com.polidoro.agendaai.agendaai.repository;

import com.polidoro.agendaai.agendaai.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
