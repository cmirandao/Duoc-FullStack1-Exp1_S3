package com.semana3.petshop.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.semana3.petshop.models.Send;
import com.semana3.petshop.repositories.SendRepository;

import java.util.List;

@Service
public class SendService {
    @Autowired
    private SendRepository repository;

    public List<Send> getAll() {
        return repository.findAll();
    }

    public Send searchById(Long id) {
        return repository.findAll().stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public String newDelivery(String product, String client) {
        // Validaciones básicas
        if (product == null || product.trim().isEmpty() || client == null || client.trim().isEmpty()) {
            return "Error: El nombre del producto y el cliente son obligatorios.";
        }
        Send newSend = new Send(null, product, client, "Pendiente", "Oficina de Origen");
        repository.save(newSend);
        return "Envío numero "+newSend.getId()+" registrado con éxito.";
    }

    public String updateStatus(Long id, String newStatus, String newLocation) {
        Send delivery = searchById(id);
        if (delivery != null) {
            delivery.setStatus(newStatus);
            delivery.setActualLocation(newLocation);
            return "Estado actualizado correctamente.";
        }
        return "Error: Envio numero "+id+" no encontrado.";
    }
}
