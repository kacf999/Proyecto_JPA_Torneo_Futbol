package org.torneo.vistas.GestionarEquipos;

import org.torneo.controlador.GestorEquipos;

import javax.swing.*;
import java.awt.*;

public class FormModificarEquipo extends JFrame {
    private GestorEquipos gestor;

    public FormModificarEquipo(GestorEquipos gestor) {
        this.gestor = gestor;
        setTitle("Modificar Equipo");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtId = new JTextField();
        JTextField txtNuevoNombre = new JTextField();
        JButton btnModificar = new JButton("Modificar");

        panel.add(new JLabel("ID del Equipo:"));
        panel.add(txtId);
        panel.add(new JLabel("Nuevo Nombre:"));
        panel.add(txtNuevoNombre);
        panel.add(new JLabel(""));
        panel.add(btnModificar);

        add(panel);

        btnModificar.addActionListener(e -> {
            String id = txtId.getText().trim();
            String nuevoNombre = txtNuevoNombre.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El ID del equipo es obligatorio.");
                return;
            }

            if (nuevoNombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nuevo nombre no puede estar vacío.");
                return;
            }

            try {
                gestor.modificarEquipo(id, nuevoNombre);
                JOptionPane.showMessageDialog(this, "Equipo modificado correctamente.");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}