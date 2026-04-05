package com.maria.librosapi.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    @JsonBackReference("usuario-prestamos")
    private Usuario usuario;

    @ManyToOne
    @JoinColumn(name = "libro_id")
    @JsonBackReference("libro-prestamos")
    private Libro libro;
}