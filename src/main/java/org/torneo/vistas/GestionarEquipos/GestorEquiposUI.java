package org.torneo.vistas.GestionarEquipos;

import org.torneo.controlador.GestorEquipos;

import javax.swing.*;
import java.awt.*;

public class GestorEquiposUI extends JFrame {
    private GestorEquipos gestor;

    public GestorEquiposUI(GestorEquipos gestor) {
        this.gestor = gestor;
        setTitle("Gestión de Equipos - Torneo Y2K");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(7, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton btnAgregar = new JButton("Agregar Equipo");
        JButton btnEliminar = new JButton("Eliminar Equipo");
        JButton btnModificar = new JButton("Modificar Equipo");
        JButton btnBuscar = new JButton("Buscar Equipo por ID");
        JButton btnListar = new JButton("Listar Todos los Equipos");
        JButton btnBuscarNombre = new JButton("Buscar por Nombre");
        JButton btnSalir = new JButton("Salir");

        // Agregar action listeners
        btnAgregar.addActionListener(e -> abrirFormularioAgregar());
        btnEliminar.addActionListener(e -> abrirFormularioEliminar());
        btnModificar.addActionListener(e -> abrirFormularioModificar());
        btnBuscar.addActionListener(e -> abrirFormularioBuscar());
        btnListar.addActionListener(e -> abrirMostrarEquipos());
        btnBuscarNombre.addActionListener(e -> abrirBuscarPorNombre());
        btnSalir.addActionListener(e -> {
            gestor.cerrarRecursos();
            dispose();
        });

        // Agregar botones al panel
        panel.add(btnAgregar);
        panel.add(btnEliminar);
        panel.add(btnModificar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnBuscarNombre);
        panel.add(btnSalir);

        add(panel);
    }

    private void abrirFormularioAgregar() {
        new FormAgregarEquipo(gestor).setVisible(true);
    }

    private void abrirFormularioEliminar() {
        new FormEliminarEquipo(gestor).setVisible(true);
    }

    private void abrirFormularioModificar() {
        new FormModificarEquipo(gestor).setVisible(true);
    }

    private void abrirFormularioBuscar() {
        new FormBuscarEquipo(gestor).setVisible(true);
    }

    private void abrirMostrarEquipos() {
        new FormMostrarEquipos(gestor).setVisible(true);
    }

    private void abrirBuscarPorNombre() {
        SwingUtilities.invokeLater(() -> {
            new FormBuscarEquipoPorNombre(gestor).setVisible(true);
        });
    }
}
