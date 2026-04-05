package com.maria.librosapi.service;

import com.maria.librosapi.model.Prestamo;
import com.maria.librosapi.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    public List<Prestamo> obtenerTodos() {
        return prestamoRepository.findAll();
    }

    public Optional<Prestamo> obtenerPorId(Long id) {
        return prestamoRepository.findById(id);
    }

    public Prestamo guardar(Prestamo prestamo) {
        return prestamoRepository.save(prestamo);
    }

    public Prestamo actualizar(Long id, Prestamo prestamoActualizado) {
        return prestamoRepository.findById(id).map(prestamo -> {
            prestamo.setFechaPrestamo(prestamoActualizado.getFechaPrestamo());
            prestamo.setFechaDevolucion(prestamoActualizado.getFechaDevolucion());
            prestamo.setUsuario(prestamoActualizado.getUsuario());
            prestamo.setLibro(prestamoActualizado.getLibro());
            return prestamoRepository.save(prestamo);
        }).orElse(null);
    }

    public void eliminar(Long id) {
        prestamoRepository.deleteById(id);
    }
}