package org.torneo.vistas.GestionarPartidos;

import org.torneo.controlador.GestionarPartidos;
import org.torneo.modelo.Gol;
import org.torneo.modelo.Jugador;
import org.torneo.modelo.Partido;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FormRegistrarGoles extends JDialog {
    private int totalGoles;
    private List<Gol> goles = new ArrayList<>();
    private GestionarPartidos gestor;

    public FormRegistrarGoles(Window owner, String titulo, int totalGoles, GestionarPartidos gestor) {
        super(owner, titulo, ModalityType.APPLICATION_MODAL);
        this.totalGoles = totalGoles;
        this.gestor = gestor;
        initUI();
        setSize(400, 250);
        setLocationRelativeTo(owner);
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        JTextField txtIdGol = new JTextField();
        JTextField txtIdJugador = new JTextField();
        JTextField txtMinuto = new JTextField();

        JLabel lblInfo = new JLabel("Goles ingresados: 0 / " + totalGoles);
        JButton btnAgregar = new JButton("Agregar Gol");
        JButton btnTerminar = new JButton("Terminar");

        panel.add(new JLabel("ID Gol:")); panel.add(txtIdGol);
        panel.add(new JLabel("ID Jugador:")); panel.add(txtIdJugador);
        panel.add(new JLabel("Minuto:")); panel.add(txtMinuto);
        panel.add(btnAgregar); panel.add(btnTerminar);

        this.setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(lblInfo, BorderLayout.SOUTH);

        btnAgregar.addActionListener(e -> {
            if (goles.size() >= totalGoles) {
                JOptionPane.showMessageDialog(this, "Ya ingresaste todos los goles requeridos.");
                return;
            }
            String idGol = txtIdGol.getText().trim();
            String idJugador = txtIdJugador.getText().trim();
            String minuto = txtMinuto.getText().trim();

            if (idGol.isEmpty() || idJugador.isEmpty() || minuto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Completa todos los campos para el gol.");
                return;
            }

            try {
                GestionarPartidos gp = gestor;
                Jugador jugador = gp.buscarJugadorID(idJugador);
                Gol gol = new Gol();
                gol.setId(idGol);
                gol.setJugador(jugador);
                gol.setMinuto(minuto);
                goles.add(gol);

                lblInfo.setText("Goles ingresados: " + goles.size() + " / " + totalGoles);
                txtIdGol.setText("");
                txtIdJugador.setText("");
                txtMinuto.setText("");

                if (goles.size() == totalGoles) {
                    JOptionPane.showMessageDialog(this, "Se registraron todos los goles.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al validar jugador: " + ex.getMessage());
            }
        });

        btnTerminar.addActionListener(e -> {
            this.dispose();
        });
    }

    public List<Gol> getGoles() {
        return goles;
    }
}
