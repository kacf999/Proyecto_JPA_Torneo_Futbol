package org.torneo.vistas.GestionarJugadores;

import org.torneo.controlador.GestorJugadores;
import org.torneo.modelo.Jugador;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormMostrarJugadores extends JFrame {
    private GestorJugadores gestor;

    public FormMostrarJugadores(GestorJugadores gestor) {
        this.gestor = gestor;
        setTitle("Lista de Jugadores");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        String[] columnas = {"ID", "Nombre", "Equipo", "Posición", "Fecha Nacimiento"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);

        try {
            List<Jugador> jugadores = gestor.mostrarJugadores();
            for (Jugador jugador : jugadores) {
                Object[] fila = {
                        jugador.getId(),
                        jugador.getNombre(),
                        jugador.getEquipo().getNombre(),
                        jugador.getPosicion().getNombre(),
                        jugador.getFechaNacimiento()
                };
                modeloTabla.addRow(fila);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar jugadores: " + e.getMessage());
        }

        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        add(scrollPane, BorderLayout.CENTER);
    }
}
