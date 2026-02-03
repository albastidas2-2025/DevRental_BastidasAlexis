package com.espe.model;

public class Vehiculo {
    private String placa;
    private String marca;
    private double precio;

    public Vehiculo() {}

    public Vehiculo(String placa, String marca, double precio) {
        this.placa = placa;
        this.marca = marca;
        this.precio = precio;
    }

    // Getters y Setters
    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
}
