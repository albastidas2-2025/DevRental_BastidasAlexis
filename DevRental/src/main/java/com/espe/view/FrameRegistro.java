package com.espe.view;

import com.espe.controller.VehiculoController;
import javax.swing.*;
import java.awt.*;

public class FrameRegistro extends JFrame {
    private JTextField txtPlaca = new JTextField(10);
    private JTextField txtMarca = new JTextField(10);
    private JTextField txtPrecio = new JTextField(10);
    private JButton btnRegistrar = new JButton("Registrar");

    private VehiculoController controller;

    public FrameRegistro(VehiculoController controller) {
        this.controller = controller;
        setLayout(new FlowLayout());
        add(new JLabel("Placa:")); add(txtPlaca);
        add(new JLabel("Marca:")); add(txtMarca);
        add(new JLabel("Precio:")); add(txtPrecio);
        add(btnRegistrar);

        btnRegistrar.addActionListener(e -> {
            String respuesta = controller.procesarRegistro(
                    txtPlaca.getText(), txtMarca.getText(), txtPrecio.getText()
            );
            JOptionPane.showMessageDialog(this, respuesta);
        });

        pack();
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }
}
