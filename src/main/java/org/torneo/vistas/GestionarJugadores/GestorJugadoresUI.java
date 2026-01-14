package org.torneo.vistas.GestionarJugadores;

import javax.swing.*;
import java.awt.*;

import org.torneo.controlador.GestorJugadores;

public class GestorJugadoresUI extends  JFrame{
    private GestorJugadores gestor;

    public GestorJugadoresUI(GestorJugadores gestor) {
        this.gestor = gestor;
        setTitle("Gestión de Jugadores - Torneo Y2K");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));

        JButton btnAgregar = new JButton("Agregar Jugador");
        JButton btnEliminar = new JButton("Eliminar Jugador");
        JButton btnModificar = new JButton("Modificar Jugador");
        JButton btnBuscar = new JButton("Buscar Jugador");
        JButton btnListar = new JButton("Listar Jugadores");
        JButton btnSalir = new JButton("Salir");

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        btnAgregar.addActionListener(e -> abrirFormularioAgregar());
        btnEliminar.addActionListener(e -> abrirFormularioEliminar());
        btnModificar.addActionListener(e -> abrirFormularioModificar());
        btnBuscar.addActionListener(e -> abrirFormularioBuscar());
        btnListar.addActionListener(e -> abrirMostrarJugadores());
        btnSalir.addActionListener(e -> {
            gestor.cerrarRecursos();
            dispose();
        });

        panel.add(btnAgregar);
        panel.add(btnEliminar);
        panel.add(btnModificar);
        panel.add(btnBuscar);
        panel.add(btnListar);
        panel.add(btnSalir);

        add(panel);
    }

    private void abrirFormularioAgregar() {
        new FormAgregarJugador(gestor).setVisible(true);
    }

    private void abrirFormularioEliminar() {
        new FormEliminarJugador(gestor).setVisible(true);
    }

    private void abrirFormularioModificar() {
        new FormModificarJugador(gestor).setVisible(true);
    }

    private void abrirFormularioBuscar() {
        new FormBuscarJugador(gestor).setVisible(true);
    }

    private void abrirMostrarJugadores(){
        new FormMostrarJugadores(gestor).setVisible(true);
    }

}
