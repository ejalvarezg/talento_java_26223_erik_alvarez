
package com.ejemplo.articulos.controller;

import com.ejemplo.articulos.model.Articulo;
import com.ejemplo.articulos.service.ArticuloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*") // Permite solicitudes desde cualquier origen (CORS)
@RestController // Controlador REST que maneja solicitudes HTTP y devuelve respuestas JSON
@RequestMapping("/api/articulos") // http://localhost:8080/api/articulos
public class ArticuloController {

    // Inyección de dependencias del servicio de artículos
    private final ArticuloService articuloService;

    // Constructor para inyectar dependencias
    // El uso de @Autowired permite que Spring inyecte automáticamente la instancia de ArticuloService
    @Autowired
    public ArticuloController(ArticuloService articuloService) {
        this.articuloService = articuloService;
    }

    @GetMapping
    public List<Articulo> listar() {
        return articuloService.listarArticulos();
    }

    @GetMapping("/{id}")
    // ResponseEntity es una clase que representa toda la respuesta HTTP: estado, cabeceras y cuerpo.
    // Si el artículo existe, devuelve 200 OK con el artículo; si no, devuelve 404 Not Found.
    // @PathVariable indica que el valor de la variable "id" en la URL se pasará como argumento al método
    public ResponseEntity<Articulo> obtenerPorId(@PathVariable Long id) {
        // Optional es una clase contenedora que puede contener un valor o estar vacía
        // Si el artículo existe, devuelve ResponseEntity.ok(articulo); si no, devuelve ResponseEntity.notFound().build()
        return articuloService.obtenerArticuloPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Articulo crear(@RequestBody Articulo articulo) {
        return articuloService.guardarArticulo(articulo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Articulo> actualizar(@PathVariable Long id, @RequestBody Articulo articulo) {
        if (articuloService.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(articuloService.actualizarArticulo(id, articulo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (articuloService.obtenerArticuloPorId(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        articuloService.eliminarArticulo(id);
        return ResponseEntity.noContent().build();
    }
}
