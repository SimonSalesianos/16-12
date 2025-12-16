package com.salesianostriana.demo.repositorios;

import com.salesianostriana.demo.entidades.Venue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VenueRepository extends JpaRepository<Venue, Long> {


}
