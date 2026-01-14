package org.torneo.vistas.GestionarJugadores;

import org.torneo.controlador.GestorJugadores;
import org.torneo.modelo.Jugador;

import javax.swing.*;
import java.awt.*;

public class FormBuscarJugador extends JFrame {
    private GestorJugadores gestor;

    public FormBuscarJugador(GestorJugadores gestor) {
        this.gestor = gestor;
        setTitle("Buscar Jugador");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(6, 1, 5, 5));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField txtId = new JTextField();
        JButton btnBuscar = new JButton("Buscar");

        JLabel lblNombre = new JLabel("Nombre: ");
        JLabel lblEquipo = new JLabel("Equipo: ");
        JLabel lblPosicion = new JLabel("Posición: ");
        JLabel lblFechaNac = new JLabel("Fecha de Nacimiento: ");

        panel.add(new JLabel("ID del Jugador:"));
        panel.add(txtId);
        panel.add(btnBuscar);
        panel.add(lblNombre);
        panel.add(lblEquipo);
        panel.add(lblPosicion);
        panel.add(lblFechaNac);

        add(panel);

        btnBuscar.addActionListener(e -> {
            String id = txtId.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un ID.");
                return;
            }

            try {
                Jugador jugador = gestor.buscarJugador(id);

                lblNombre.setText("Nombre: " + jugador.getNombre());
                lblEquipo.setText("Equipo: " + jugador.getEquipo().getNombre());
                lblPosicion.setText("Posición: " + jugador.getPosicion().getNombre());
                lblFechaNac.setText("Fecha de Nacimiento: " + jugador.getFechaNacimiento().toString());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
