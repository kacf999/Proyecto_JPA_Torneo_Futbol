package org.torneo.vistas.GestionarEquipos;

import org.torneo.controlador.GestorEquipos;

import javax.swing.*;
import java.awt.*;

public class FormAgregarEquipo extends JFrame {
    private GestorEquipos gestor;

    public FormAgregarEquipo(GestorEquipos gestor) {
        this.gestor = gestor;
        setTitle("Agregar Equipo");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JButton btnGuardar = new JButton("Guardar");

        panel.add(new JLabel("ID Equipo (5 chars):"));
        panel.add(txtId);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel(""));
        panel.add(btnGuardar);

        add(panel);

        btnGuardar.addActionListener(e -> {
            String id = txtId.getText().trim();
            String nombre = txtNombre.getText().trim();

            if (id.isEmpty() || nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios.");
                return;
            }

            if (id.length() != 5) {
                JOptionPane.showMessageDialog(this, "El ID debe tener exactamente 5 caracteres.");
                return;
            }

            try {
                gestor.agregarEquipo(id, nombre);
                JOptionPane.showMessageDialog(this, "Equipo agregado correctamente");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}