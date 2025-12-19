package com.salesianostriana.demo.servicios;

import com.salesianostriana.demo.entidades.Event;
import com.salesianostriana.demo.entidades.Organizer;
import com.salesianostriana.demo.entidades.Venue;
import com.salesianostriana.demo.repositorios.EventRepository;
import com.salesianostriana.demo.repositorios.OrganizerRepository;
import com.salesianostriana.demo.repositorios.VenueRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;



@Service
@RequiredArgsConstructor
public class EventServices {

    private final EventRepository eventRepository;
    private final OrganizerRepository organizerRepository;
    private final VenueRepository venueRepository;





}