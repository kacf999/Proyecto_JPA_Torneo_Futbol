package org.torneo.vistas.GestionarEquipos;

import org.torneo.controlador.GestorEquipos;

import javax.swing.*;
import java.awt.*;

public class FormEliminarEquipo extends JFrame {
    private GestorEquipos gestor;

    public FormEliminarEquipo(GestorEquipos gestor) {
        this.gestor = gestor;
        setTitle("Eliminar Equipo");
        setSize(400, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtId = new JTextField();
        JButton btnEliminar = new JButton("Eliminar");

        panel.add(new JLabel("ID del Equipo:"));
        panel.add(txtId);
        panel.add(new JLabel(""));
        panel.add(btnEliminar);

        add(panel);

        btnEliminar.addActionListener(e -> {
            String id = txtId.getText().trim();

            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa un ID.");
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                    this,
                    "¿Estás seguro de eliminar el equipo con ID: " + id + "?",
                    "Confirmar Eliminación",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                try {
                    gestor.eliminarEquipo(id);
                    JOptionPane.showMessageDialog(this, "Equipo eliminado correctamente.");
                    dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
        });
    }
}