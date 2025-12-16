package com.salesianostriana.demo.servicios;

import com.salesianostriana.demo.repositorios.AttendeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class VenueServices {


    private final AttendeeRepository attendeeRepository;

}
