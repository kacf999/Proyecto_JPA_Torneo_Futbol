package org.torneo.vistas.GestionarEquipos;
import org.torneo.controlador.GestorEquipos;
import org.torneo.modelo.Equipo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FormBuscarEquipoPorNombre extends JFrame {
    private GestorEquipos gestor;

    public FormBuscarEquipoPorNombre(GestorEquipos gestor) {
        this.gestor = gestor;
        setTitle("Buscar Equipos por Nombre");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initUI();
    }

    private void initUI() {
        JPanel panelBusqueda = new JPanel(new BorderLayout(5, 5));
        JTextField txtBusqueda = new JTextField();
        JButton btnBuscar = new JButton("Buscar");

        panelBusqueda.add(new JLabel("Nombre del equipo:"), BorderLayout.WEST);
        panelBusqueda.add(txtBusqueda, BorderLayout.CENTER);
        panelBusqueda.add(btnBuscar, BorderLayout.EAST);

        String[] columnas = {"ID", "Nombre"};
        DefaultTableModel modeloTabla = new DefaultTableModel(columnas, 0);
        JTable tabla = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tabla);

        getContentPane().add(panelBusqueda, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        // Acción del botón Buscar
        btnBuscar.addActionListener(e -> {
            String texto = txtBusqueda.getText().trim();
            if (texto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingresa un nombre o parte del nombre del equipo.");
                return;
            }

            try {
                List<Equipo> resultados = gestor.buscarEquiposPorNombre(texto);

                modeloTabla.setRowCount(0); // Limpiar tabla

                if (resultados.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "No se encontraron equipos.");
                } else {
                    for (Equipo equipo : resultados) {
                        modeloTabla.addRow(new Object[]{
                                equipo.getId(),
                                equipo.getNombre()
                        });
                    }
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error al buscar equipos: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
