package com.maria.librosapi.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String genero;
    private int anio;
    private boolean disponible;

    @ManyToOne
    @JoinColumn(name = "autor_id")
    @JsonBackReference("autor-libros")
    private Autor autor;

    @OneToMany(mappedBy = "libro")
    @JsonManagedReference("libro-prestamos")
    private List<Prestamo> prestamos;
}