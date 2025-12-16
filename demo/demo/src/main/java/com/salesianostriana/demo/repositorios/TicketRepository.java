package com.salesianostriana.demo.repositorios;

import com.salesianostriana.demo.entidades.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TicketRepository extends JpaRepository<Ticket, Long> {


}
