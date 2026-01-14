package org.torneo;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.torneo.controlador.GestionarPartidos;
import org.torneo.controlador.GestorEquipos;
import org.torneo.controlador.GestorJugadores;
import org.torneo.vistas.GestionarEquipos.GestorEquiposUI;
import org.torneo.vistas.GestionarJugadores.GestorJugadoresUI;
import org.torneo.vistas.GestionarPartidos.GestorPartidosUI;
import org.torneo.vistas.MenuPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MenuPrincipal().setVisible(true));



    }
}