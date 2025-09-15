package com.joanch.controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joanch.modelo.entidad.cliente;
import com.joanch.repositorio.ClienteRepositorio;


@RestController
@RequestMapping("/cliente")
public class ClienteControlador {
	
	@Autowired
	
	private ClienteRepositorio ClienteRepo;
	
	@GetMapping
	public List<cliente> getAll() {
        return ClienteRepo.findAll();
    }
	@PostMapping
	 public cliente create(@RequestBody cliente cliente) {
        return ClienteRepo.save(cliente);
    }
	
	@PutMapping("/{id}")
    public cliente update(@PathVariable Long id, @RequestBody cliente clienteDetails) {
        cliente cliente = ClienteRepo.findById(id).orElseThrow();
        cliente.setNombre(clienteDetails.getNombre());
        cliente.setCorreo(clienteDetails.getCorreo());
        cliente.setTelefono(clienteDetails.getTelefono());
        return ClienteRepo.save(cliente);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ClienteRepo.deleteById(id);
    }
	
	
	

}
