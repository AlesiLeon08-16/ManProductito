package com.example.demo.controller;

import com.example.demo.entity.Producto;
import com.example.demo.service.ProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService service;

    @Autowired
    private SimpMessagingTemplate msgTemplate; // ← AGREGAR

    @GetMapping
    public List<Producto> listar() { return service.listar(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Integer id) {
        return service.buscar(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Producto crear(@RequestBody Producto p) {
        Producto guardado = service.guardar(p);
        msgTemplate.convertAndSend("/topic/productos", service.listar()); // ← AGREGAR
        return guardado;
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody Producto p) {
        return service.buscar(id).map(e -> {
            p.setCodiProd(id);
            Producto actualizado = service.guardar(p);
            msgTemplate.convertAndSend("/topic/productos", service.listar()); // ← AGREGAR
            return ResponseEntity.ok(actualizado);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        service.eliminar(id);
        msgTemplate.convertAndSend("/topic/productos", service.listar()); // ← AGREGAR
        return ResponseEntity.ok().build();
    }
}