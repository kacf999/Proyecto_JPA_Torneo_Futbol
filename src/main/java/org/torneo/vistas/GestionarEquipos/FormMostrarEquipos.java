package org.torneo.vistas.GestionarEquipos;

import org.torneo.controlador.GestorEquipos;
import org.torneo.modelo.Equipo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormMostrarEquipos extends JFrame {
    private GestorEquipos gestor;

    public FormMostrarEquipos(GestorEquipos gestor) {
        this.gestor = gestor;
        setTitle("Lista de Equipos");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        String[] columnas = {"ID", "Nombre", "Cantidad de Jugadores"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer la tabla de solo lectura
            }
        };

        try {
            List<Equipo> equipos = gestor.listarEquipos();
            for (Equipo equipo : equipos) {
                Object[] fila = {
                        equipo.getId(),
                        equipo.getNombre(),
                        equipo.getJugadores().size()
                };
                modeloTabla.addRow(fila);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al cargar equipos: " + e.getMessage());
        }

        JTable tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        // Mejorar la visualización de la tabla
        tabla.getColumnModel().getColumn(0).setPreferredWidth(80);  // ID
        tabla.getColumnModel().getColumn(1).setPreferredWidth(200); // Nombre
        tabla.getColumnModel().getColumn(2).setPreferredWidth(120); // Cantidad Jugadores

        JScrollPane scrollPane = new JScrollPane(tabla);
        add(scrollPane, BorderLayout.CENTER);

        // Agregar panel inferior con estadísticas
        JPanel panelInferior = new JPanel(new FlowLayout());
        panelInferior.add(new JLabel("Total de equipos: " + modeloTabla.getRowCount()));
        add(panelInferior, BorderLayout.SOUTH);
    }
}