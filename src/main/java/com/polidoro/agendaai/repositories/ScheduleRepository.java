package com.polidoro.agendaai.repositories;

import com.polidoro.agendaai.entities.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Query("""
    SELECT sched FROM Schedule sched
    JOIN sched.client
    WHERE UPPER(sched.client.name ) LIKE UPPER(CONCAT(:name, '%') ) 
""")
    Page<Schedule> searchByName(Pageable pageable, String name);

}
