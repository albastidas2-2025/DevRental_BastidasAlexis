package com.espe.controller;

import com.espe.model.Vehiculo;
import com.espe.service.VehiculoService;

public class VehiculoController {
    private final VehiculoService service;

    public VehiculoController(VehiculoService service) {
        this.service = service;
    }

    public String procesarRegistro(String placa, String marca, String precioStr) {
        try {
            double precio = Double.parseDouble(precioStr);
            Vehiculo v = new Vehiculo(placa, marca, precio);
            service.registrarVehiculo(v);
            return "Éxito: Vehículo guardado.";
        } catch (NumberFormatException e) {
            return "Error: Precio inválido.";
        } catch (Exception e) {
            return e.getMessage();
        }
    }
}
