package com.joanch.modelo.entidad;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class pago {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    private Double monto;
	    private String metodo;
	    private boolean estado;

	    @OneToOne
	    private pedido pedido;

	    // Getters y Setters
	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }
	    public Double getMonto() { return monto; }
	    public void setMonto(Double monto) { this.monto = monto; }
	    public String getMetodo() { return metodo; }
	    public void setMetodo(String metodo) { this.metodo = metodo; }
	    public boolean isEstado() { return estado; }
	    public void setEstado(boolean estado) { this.estado = estado; }
	    public pedido getPedido() { return pedido; }
	    public void setPedido(pedido pedido) { this.pedido = pedido; }

}
