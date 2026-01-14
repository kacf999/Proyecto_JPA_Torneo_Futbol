package org.torneo.vistas.GestionarJugadores;

import org.torneo.controlador.GestorJugadores;

import javax.swing.*;
import java.awt.*;

public class FormEliminarJugador extends JFrame {
    private GestorJugadores gestor;

    public FormEliminarJugador(GestorJugadores gestor) {
        this.gestor = gestor;
        setTitle("Eliminar Jugador");
        setSize(600, 400);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(2, 2));
        JLabel lblId = new JLabel("ID del jugador:");
        JTextField txtId = new JTextField();
        JButton btnEliminar = new JButton("Eliminar");

        panel.add(lblId);
        panel.add(txtId);
        panel.add(new JLabel());
        panel.add(btnEliminar);

        add(panel);

        btnEliminar.addActionListener(e -> {
            String id = txtId.getText();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor ingresa un ID.");
                return;
            }

            try {
                gestor.eliminarJugador(id);
                JOptionPane.showMessageDialog(this, "Jugador eliminado correctamente.");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
