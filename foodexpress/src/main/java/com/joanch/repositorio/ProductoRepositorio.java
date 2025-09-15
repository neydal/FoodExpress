package com.joanch.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.joanch.modelo.entidad.producto;

@Repository
@Component
public interface ProductoRepositorio extends JpaRepository<producto, Long> {

}
