package com.gustavo.actividades.model;

import jakarta.persistence.*;

@Entity
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    // Getters y setters
}

enum Rol {
    DIGITADOR, APROBADOR, ADMINISTRADOR
}
