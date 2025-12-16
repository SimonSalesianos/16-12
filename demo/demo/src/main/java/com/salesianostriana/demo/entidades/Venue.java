package com.salesianostriana.demo.entidades;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;


@Entity
    @Table(name = "venues")
    @NoArgsConstructor
    @AllArgsConstructor
    public class Venue {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        private String address;

        private String city;

        private String country;

        private Integer capacity;

        @OneToMany(mappedBy = "venue", cascade = CascadeType.ALL)
        private List<Event> events = new ArrayList<>();
    }







