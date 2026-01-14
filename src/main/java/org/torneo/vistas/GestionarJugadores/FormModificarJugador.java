package org.torneo.vistas.GestionarJugadores;

import org.torneo.controlador.GestorJugadores;

import javax.swing.*;
import java.awt.*;

public class FormModificarJugador extends JFrame {
    private GestorJugadores gestor;

    public FormModificarJugador(GestorJugadores gestor) {
        this.gestor = gestor;
        setTitle("Modificar Jugador");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(7, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtId = new JTextField();
        JTextField txtNuevoNombre = new JTextField();
        JTextField txtNuevoIdEquipo = new JTextField();
        JComboBox<String> cmbNuevaPosicion = new JComboBox<>(new String[]{"", "Centro", "Defensa", "Delantero", "Portero"});
        JTextField txtNuevaFechaNacimiento = new JTextField();

        JButton btnModificar = new JButton("Modificar");

        panel.add(new JLabel("ID del Jugador:"));
        panel.add(txtId);

        panel.add(new JLabel("Nuevo Nombre (opcional):"));
        panel.add(txtNuevoNombre);

        panel.add(new JLabel("Nuevo ID del Equipo (opcional):"));
        panel.add(txtNuevoIdEquipo);

        panel.add(new JLabel("Nueva Posición (opcional):"));
        panel.add(cmbNuevaPosicion);

        panel.add(new JLabel("Nueva Fecha de Nacimiento (YYYY-MM-DD, opcional):"));
        panel.add(txtNuevaFechaNacimiento);

        panel.add(new JLabel());
        panel.add(btnModificar);

        add(panel);

        btnModificar.addActionListener(e -> {
            String id = txtId.getText();
            String nombre = txtNuevoNombre.getText();
            String idEquipo = txtNuevoIdEquipo.getText();
            String fechaNacimiento = txtNuevaFechaNacimiento.getText();

            String posicionId = switch (cmbNuevaPosicion.getSelectedItem().toString()) {
                case "Centro" -> "CENTR";
                case "Defensa" -> "DEFEN";
                case "Delantero" -> "DELAN";
                case "Portero" -> "PORTE";
                default -> ""; // Ninguna seleccionada
            };

            try {
                gestor.modificarJugador(
                        id,
                        nombre.isBlank() ? null : nombre,
                        idEquipo.isBlank() ? null : idEquipo,
                        posicionId.isBlank() ? null : posicionId,
                        fechaNacimiento.isBlank() ? null : fechaNacimiento
                );
                JOptionPane.showMessageDialog(this, "Jugador modificado correctamente.");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
