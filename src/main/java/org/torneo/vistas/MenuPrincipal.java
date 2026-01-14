package org.torneo.vistas;

import org.torneo.controlador.*;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.torneo.vistas.GestionarEquipos.GestorEquiposUI;
import org.torneo.vistas.GestionarJugadores.GestorJugadoresUI;
import org.torneo.vistas.GestionarPartidos.GestorPartidosUI;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    private EntityManagerFactory emf;

    public MenuPrincipal() {
        setTitle("Sistema de Gestión de Torneo");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        emf = Persistence.createEntityManagerFactory("torneo");

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(4, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton btnJugadores = new JButton("Gestión de Jugadores");
        JButton btnEquipos = new JButton("Gestión de Equipos");
        JButton btnPartidos = new JButton("Gestión de Partidos");
        JButton btnSalir = new JButton("Salir");

        panel.add(btnJugadores);
        panel.add(btnEquipos);
        panel.add(btnPartidos);
        panel.add(btnSalir);

        add(panel);

        btnJugadores.addActionListener(e -> {
            GestorJugadores gestorJugadores = new GestorJugadores(emf);
            new GestorJugadoresUI(gestorJugadores).setVisible(true);
        });

        btnEquipos.addActionListener(e -> {
            GestorEquipos gestorEquipos = new GestorEquipos(emf);
            new GestorEquiposUI(gestorEquipos).setVisible(true);
        });

        btnPartidos.addActionListener(e -> {
            GestionarPartidos gestorPartidos = new GestionarPartidos(emf);
            new GestorPartidosUI(gestorPartidos).setVisible(true);
        });

        btnSalir.addActionListener(e -> {
            emf.close();
            dispose();
        });
    }

}

