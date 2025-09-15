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

import com.joanch.modelo.entidad.categoria;
import com.joanch.repositorio.CategoriaRepositorio;

@RestController
@RequestMapping("/api/categorias")
public class CategoriaControlador {
	@Autowired
    private CategoriaRepositorio categoriaRepositorio;

    // GET: obtener todas las categorías
    @GetMapping
    public List<categoria> getAllCategorias() {
        return categoriaRepositorio.findAll();
    }

    // GET: obtener categoría por ID
    @GetMapping("/{id}")
    public categoria getCategoriaById(@PathVariable Long id) {
        return categoriaRepositorio.findById(id).orElse(null);
    }


	@PostMapping
    public categoria createCategoria(@RequestBody categoria categoria) {
        return categoriaRepositorio.save(categoria);
    }

    // PUT: actualizar categoría
    @PutMapping("/{id}")
    public categoria updateCategoria(@PathVariable Long id, @RequestBody categoria categoriaDetalles) {
        categoria categoria = categoriaRepositorio.findById(id).orElse(null);
        if (categoria != null) {
            categoria.setNombre(categoriaDetalles.getNombre());
            categoria.setDescripcion(categoriaDetalles.getDescripcio());
            return categoriaRepositorio.save(categoria);
        }
        return null;
    }

    // DELETE: eliminar categoría
    @DeleteMapping("/{id}")
    public String deleteCategoria(@PathVariable Long id) {
        categoriaRepositorio.deleteById(id);
        return "Categoría eliminada con id " + id;
    }
	
	
}
