package com.maria.librosapi.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;
import java.util.List;

@Data
@Entity
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    // Relación 1:N → un autor tiene muchos libros
    @OneToMany(mappedBy = "autor")
    @JsonManagedReference("autor-libros")
    private List<Libro> libros;
}