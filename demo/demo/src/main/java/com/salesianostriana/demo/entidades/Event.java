package com.salesianostriana.demo.entidades;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
    @Table(name = "events")
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public class Event {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        private String description;

        private LocalDateTime eventDate;

        private LocalDateTime eventEndDate;

        private Integer availableTickets;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "organizer_id", nullable = false)
        private Organizer organizer;

        @ManyToOne(fetch = FetchType.LAZY)
        @JoinColumn(name = "venue_id", nullable = false)
        private Venue venue;

        @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
        private List<Ticket> tickets = new ArrayList<>();

        @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
        private List<StaffAssignment> staffAssignments = new ArrayList<>();
    }




