package org.torneo.vistas.GestionarEquipos;

import org.torneo.controlador.GestorEquipos;
import org.torneo.modelo.Equipo;

import javax.swing.*;
import java.awt.*;

public class FormBuscarEquipo extends JFrame {
    private GestorEquipos gestor;

    public FormBuscarEquipo(GestorEquipos gestor) {
        this.gestor = gestor;
        setTitle("Buscar Equipo");
        setSize(500, 300);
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
        JLabel lblCantidadJugadores = new JLabel("Cantidad de Jugadores: ");
        JLabel lblInfoJugadores = new JLabel("");

        panel.add(new JLabel("ID del Equipo:"));
        panel.add(txtId);
        panel.add(btnBuscar);
        panel.add(lblNombre);
        panel.add(lblCantidadJugadores);
        panel.add(lblInfoJugadores);

        add(panel);

        btnBuscar.addActionListener(e -> {
            String id = txtId.getText().trim();
            if (id.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese un ID.");
                return;
            }

            try {
                Equipo equipo = gestor.buscarEquipoPorId(id);

                lblNombre.setText("Nombre: " + equipo.getNombre());
                lblCantidadJugadores.setText("Cantidad de Jugadores: " + equipo.getJugadores().size());

                // Mostrar información de jugadores si tiene
                if (!equipo.getJugadores().isEmpty()) {
                    StringBuilder jugadoresInfo = new StringBuilder("<html>Jugadores:<br>");
                    equipo.getJugadores().forEach(jugador ->
                            jugadoresInfo.append("• ").append(jugador.getNombre())
                                    .append(" (").append(jugador.getPosicion().getNombre()).append(")<br>")
                    );
                    jugadoresInfo.append("</html>");
                    lblInfoJugadores.setText(jugadoresInfo.toString());
                } else {
                    lblInfoJugadores.setText("El equipo no tiene jugadores registrados.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                // Limpiar labels en caso de error
                lblNombre.setText("Nombre: ");
                lblCantidadJugadores.setText("Cantidad de Jugadores: ");
                lblInfoJugadores.setText("");
            }
        });
    }
}
