package com.salesianostriana.demo.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Entity
    @Table(name = "organizers")
    @NoArgsConstructor
    @AllArgsConstructor
    public class Organizer {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        private String email;

        private String phone;

        private String company;

        @OneToMany(mappedBy = "organizer", cascade = CascadeType.ALL)
        private List<Event> events = new ArrayList<>();


    }



