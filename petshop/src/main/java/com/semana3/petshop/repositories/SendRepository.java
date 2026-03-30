package com.semana3.petshop.repositories;

import org.springframework.stereotype.Repository;

import com.semana3.petshop.models.Send;

import java.util.ArrayList;
import java.util.List;

@Repository
public class SendRepository {
    private List<Send> deliveries = new ArrayList<>();
    private Long currentId = 3L;

    public SendRepository() {
        // Inicialización de 3 registros de prueba
        deliveries.add(new Send(1L, "Alimento Pro Plan Gato 3kg", "Juan Pérez", "En Camino", "Centro de Distribución Norte"));
        deliveries.add(new Send(2L, "Rascador Torre Madera", "María García", "Pendiente", "Almacén Central"));
        deliveries.add(new Send(3L, "Juguete Kong para Perro", "Carlos Ruiz", "Entregado", "Domicilio Cliente"));
    }

    public List<Send> findAll() {
        return deliveries;
    }

    public void save(Send delivery) {
        // Auto Id, desde 4 en adelante
        currentId++;
        delivery.setId(currentId);
        deliveries.add(delivery);
    }
}
