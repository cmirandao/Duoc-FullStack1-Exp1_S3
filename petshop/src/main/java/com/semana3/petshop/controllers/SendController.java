package com.semana3.petshop.controllers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.semana3.petshop.models.Send;
import com.semana3.petshop.services.SendService;

import java.util.List;

@RestController
@RequestMapping("/api/envios")
public class SendController {
    @Autowired
    private SendService service;

    // Consultar todos los envíos
    @GetMapping("/listar")
    public List<Send> getAll() {
        return service.getAll();
    }

    // Consultar ubicación actual por ID
    @GetMapping("/rastrear/{id}")
    public Object searchBy(@PathVariable Long id) {
        Send s = service.searchById(id);
        return (s != null) ? s : "{\"error\": \"No se encontró el envío\"}";
    }

    // Registrar nuevo envio
    @GetMapping("/nuevo")
    public String newDelivery(@RequestParam String product, @RequestParam String client) {
        return service.newDelivery(product, client);
    }

    // Actualizar estado
    @GetMapping("/actualizar")
    public String updateStatus(@RequestParam Long id, @RequestParam String status, @RequestParam String location) {
        return service.updateStatus(id, status, location);
    }
}
