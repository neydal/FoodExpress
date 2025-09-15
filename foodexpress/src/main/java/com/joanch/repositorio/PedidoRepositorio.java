package com.joanch.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.joanch.modelo.entidad.pedido;

@Repository
@Component
public interface PedidoRepositorio extends JpaRepository<pedido, Long>{

}
