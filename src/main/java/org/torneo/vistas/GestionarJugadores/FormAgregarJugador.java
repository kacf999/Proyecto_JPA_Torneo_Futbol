package org.torneo.vistas.GestionarJugadores;

import org.torneo.controlador.GestorJugadores;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class FormAgregarJugador extends JFrame {
    private GestorJugadores gestor;

    public FormAgregarJugador(GestorJugadores gestor) {
        this.gestor = gestor;

        setTitle("Agregar Jugador");
        setSize(600, 400);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(6, 2));

        JTextField txtId = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtIdEquipo = new JTextField();
        JComboBox<String> cmbPosicion = new JComboBox<>(new String[]{"Centro", "Defensa", "Delantero", "Portero"});
        JTextField txtFecha = new JTextField("2000-01-01");

        JButton btnRegistrar = new JButton("Registrar Jugador");

        panel.add(new JLabel("ID:"));
        panel.add(txtId);
        panel.add(new JLabel("Nombre:"));
        panel.add(txtNombre);
        panel.add(new JLabel("ID Equipo:"));
        panel.add(txtIdEquipo);
        panel.add(new JLabel("Posición:"));
        panel.add(cmbPosicion);
        panel.add(new JLabel("Fecha Nacimiento (yyyy-MM-dd):"));
        panel.add(txtFecha);
        panel.add(new JLabel(""));
        panel.add(btnRegistrar);

        add(panel);

        btnRegistrar.addActionListener(e -> {
            String id = txtId.getText();
            String nombre = txtNombre.getText();
            String idEquipo = txtIdEquipo.getText();
            String posicionSeleccionada = (String) cmbPosicion.getSelectedItem();
            String posicion = switch (posicionSeleccionada) {
                case "Centro" -> "CENTR";
                case "Defensa" -> "DEFEN";
                case "Delantero" -> "DELAN";
                case "Portero" -> "PORTE";
                default -> "";
            };
            LocalDate fechaNacimiento = LocalDate.parse(txtFecha.getText());
            try {
                gestor.agregarJugador(id, nombre, idEquipo, posicion, fechaNacimiento);
                JOptionPane.showMessageDialog(this, "Jugador agregado correctamente");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
    }
}
