package com.salesianostriana.demo.repositorios;

import com.salesianostriana.demo.entidades.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {

}
