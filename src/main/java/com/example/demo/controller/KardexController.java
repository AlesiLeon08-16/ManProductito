package com.example.demo.controller;

import com.example.demo.entity.Kardex;
import com.example.demo.service.KardexService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/kardex")
public class KardexController {
    @Autowired
    private KardexService service;
    @Autowired
    private SimpMessagingTemplate messaging;

    @GetMapping
    public List<Kardex> listar() { return service.listar(); }

    @PostMapping
    public Kardex registrar(@RequestBody Kardex k) {
        Kardex guardado = service.registrar(k);
        messaging.convertAndSend("/topic/saldos", service.ultimosSaldos());
        messaging.convertAndSend("/topic/movimientos", service.listar()); // ← NUEVO
        return guardado;
    }

    @GetMapping("/saldos")
    public List<Kardex> saldos() { return service.ultimosSaldos(); }
}