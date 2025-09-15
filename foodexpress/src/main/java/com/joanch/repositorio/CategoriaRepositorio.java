package com.joanch.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.joanch.modelo.entidad.categoria;

@Repository
@Component
public interface CategoriaRepositorio extends JpaRepository<categoria, Long>{

}
