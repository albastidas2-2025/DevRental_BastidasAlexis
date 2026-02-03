package com.espe;

import com.espe.repository.IVehiculoRepository;
import com.espe.persistence.MongoVehiculoRepository;
import com.espe.service.VehiculoService;
import com.espe.controller.VehiculoController;
import com.espe.view.FrameRegistro;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
// 1. Instanciar la persistencia
        IVehiculoRepository repo = new MongoVehiculoRepository();

        // 2. Instanciar servicio con el repo
        VehiculoService service = new VehiculoService(repo);

        // 3. Instanciar controlador con el servicio
        VehiculoController controller = new VehiculoController(service);

        // 4. Iniciar la vista con el controlador
        new FrameRegistro(controller);
    }
}