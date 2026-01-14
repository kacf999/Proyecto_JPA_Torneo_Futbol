package org.torneo.vistas.GestionarPartidos;

import javax.swing.*;
import java.awt.*;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.torneo.controlador.GestionarPartidos;
import org.torneo.vistas.GestionarJugadores.FormMostrarJugadores;

public class GestorPartidosUI extends JFrame{
    private GestionarPartidos gestor;

    public GestorPartidosUI(GestionarPartidos gestor) {
        setTitle("Gestor de Partidos - Torneo Y2K");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        this.gestor = gestor;

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));

        JButton btnRegistrar = new JButton("Registrar Partido");
        JButton btnVer = new JButton("Ver Partidos");
        JButton btnSalir = new JButton("Salir");

        panel.add(btnRegistrar);
        panel.add(btnVer);
        panel.add(btnSalir);

        add(panel);

        // Acciones de botones
        btnRegistrar.addActionListener(e -> {
            FormRegistrarPartidos registrarPanel = new FormRegistrarPartidos(gestor);
            registrarPanel.setVisible(true);
        });

        btnVer.addActionListener(e -> {
            FormMostrarPartidos mostrarPanel = new FormMostrarPartidos(gestor);
            mostrarPanel.setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            gestor.cerrarRecursos();
            dispose();
        });
    }

}
