package org.torneo.vistas.GestionarPartidos;

import org.torneo.controlador.GestionarPartidos;
import org.torneo.modelo.Partido;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormMostrarPartidos extends JFrame {
    private GestionarPartidos gestor;

    public FormMostrarPartidos(GestionarPartidos gestor) {
        this.gestor = gestor;

        setTitle("Lista de Partidos");
        setSize(800, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        String[] columnas = {"ID Partido", "Equipo Local", "Equipo Visitante", "Goles Local", "Goles Visitante", "Fecha"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);

        try {
            List<Partido> partidos = gestor.mostrarPartidos();
            for (Partido partido : partidos) {
                Object[] fila = {
                        partido.getId(),
                        partido.getEquipoLocal().getNombre(),
                        partido.getEquipoVisitante().getNombre(),
                        partido.getGolesLocal(),
                        partido.getGolesVisitante(),
                        partido.getFecha()
                };
                modeloTabla.addRow(fila);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar partidos: " + e.getMessage());
        }

        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);
        add(scrollPane, BorderLayout.CENTER);
    }
}

