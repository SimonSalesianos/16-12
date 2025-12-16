package com.salesianostriana.demo.repositorios;

import com.salesianostriana.demo.entidades.Attendee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AttendeeRepository extends JpaRepository<Attendee, Long> {

    Optional<Attendee>findByEmail(String email);
}
