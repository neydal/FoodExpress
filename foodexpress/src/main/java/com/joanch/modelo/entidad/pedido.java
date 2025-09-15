package com.joanch.modelo.entidad;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

@Entity
public class pedido {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private LocalDateTime fecha;

	    @ManyToOne
	    private cliente cliente;

	    @ManyToMany
	    private List<producto> productos;

	    // Getters y Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public LocalDateTime getFecha() { return fecha; }
	    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
	    public cliente getCliente() { return cliente; }
	    public void setCliente(cliente cliente) { this.cliente = cliente; }
	    public List<producto> getProductos() { return productos; }
	    public void setProductos(List<producto> productos) { this.productos = productos; }

}
