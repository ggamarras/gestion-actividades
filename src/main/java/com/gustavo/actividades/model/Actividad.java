package com.gustavo.actividades.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Actividad {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fecha;
    private LocalTime hora;
    private String actividad;
    private String responsable;

    @Enumerated(EnumType.STRING)
    private Estado estado = Estado.PENDIENTE;

    // Getters y setters
}

enum Estado {
    PENDIENTE, APROBADO
}
