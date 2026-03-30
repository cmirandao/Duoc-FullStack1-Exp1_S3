package com.semana3.petshop.models;

public class Send {
    private Long id;
    private String petProduct;
    private String client;
    private String status; // Pendiente, En Camino, Entregado
    private String actualLocation;

    // Constructor, Getters y Setters
    public Send(Long id, String petProduct, String client, String status, String actualLocation) {
        this.id = id;
        this.petProduct = petProduct;
        this.client = client;
        this.status = status;
        this.actualLocation = actualLocation;
    }

    public Long getId() {
        return id;
    }

    public String getPetProduct() {
        return petProduct;
    }

    public String getClient() {
        return client;
    }

    public String getStatus() {
        return status;
    }

    public String getActualLocation() {
        return actualLocation;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setPetProduct(String petProduct) {
        this.petProduct = petProduct;
    }

    public void setClient(String client) {
        this.client = client;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setActualLocation(String actualLocation) {
        this.actualLocation = actualLocation;
    }
}
