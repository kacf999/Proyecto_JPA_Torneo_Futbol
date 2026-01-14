package org.torneo.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import org.torneo.modelo.Equipo;
import org.torneo.modelo.Gol;
import org.torneo.modelo.Jugador;
import org.torneo.modelo.Partido;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestionarPartidos {
    private EntityManager em;

    public GestionarPartidos(EntityManagerFactory emf){
        this.em = emf.createEntityManager();
    }


    public List<Partido> mostrarPartidos() throws Exception {
        try {
            TypedQuery<Partido> query = em.createQuery("SELECT p FROM Partido p", Partido.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al obtener la lista de partidos: " + e.getMessage(), e);
        }
    }

    public void registrarPartidoDesdeSwing(String idPartido, String idLocal, String idVisitante,
                                           int golesLocal, int golesVisitante, LocalDate fecha,
                                           Component parentComponent) {
        em.getTransaction().begin();

        try {
            Equipo equipoLocal = em.find(Equipo.class, idLocal);
            if (equipoLocal == null) {
                JOptionPane.showMessageDialog(parentComponent, "Equipo local no existe.");
                em.getTransaction().rollback();
                return;
            }

            Equipo equipoVisitante = em.find(Equipo.class, idVisitante);
            if (equipoVisitante == null) {
                JOptionPane.showMessageDialog(parentComponent, "Equipo visitante no existe.");
                em.getTransaction().rollback();
                return;
            }

            Partido partido = new Partido();
            partido.setId(idPartido);
            partido.setEquipoLocal(equipoLocal);
            partido.setEquipoVisitante(equipoVisitante);
            partido.setFecha(fecha);
            partido.setGolesLocal(golesLocal);
            partido.setGolesVisitante(golesVisitante);

            List<Gol> goles = new ArrayList<>();

            // Registrar goles equipo local
            for (int i = 0; i < golesLocal; i++) {
                Gol gol = crearGolDesdeSwing(partido, parentComponent, "local", i + 1);
                if (gol == null) {
                    em.getTransaction().rollback();
                    return;
                }
                goles.add(gol);
            }

            // Registrar goles equipo visitante
            for (int i = 0; i < golesVisitante; i++) {
                Gol gol = crearGolDesdeSwing(partido, parentComponent, "visitante", i + 1);
                if (gol == null) {
                    em.getTransaction().rollback();
                    return;
                }
                goles.add(gol);
            }

            em.persist(partido);
            for (Gol gol : goles) {
                em.persist(gol);
            }

            em.getTransaction().commit();
            JOptionPane.showMessageDialog(parentComponent, "Partido y goles registrados correctamente.");

        } catch (Exception e) {
            em.getTransaction().rollback();
            JOptionPane.showMessageDialog(parentComponent, "Error al registrar el partido: " + e.getMessage());
        }
    }

    private Gol crearGolDesdeSwing(Partido partido, Component parentComponent, String tipoEquipo, int numeroGol) {
        try {
            String idGol = JOptionPane.showInputDialog(parentComponent,
                    "Ingrese el ID del gol #" + numeroGol + " (" + tipoEquipo + "):");

            if (idGol == null || idGol.trim().isEmpty()) return null;

            String idJugador = JOptionPane.showInputDialog(parentComponent,
                    "Ingrese el ID del jugador que anotó el gol #" + numeroGol + " (" + tipoEquipo + "):");

            if (idJugador == null || idJugador.trim().isEmpty()) return null;

            Jugador jugador = em.find(Jugador.class, idJugador);
            if (jugador == null) {
                JOptionPane.showMessageDialog(parentComponent, "Jugador no encontrado con ID: " + idJugador);
                return null;
            }

            String minuto = JOptionPane.showInputDialog(parentComponent,
                    "Ingrese el minuto del gol #" + numeroGol + " (" + tipoEquipo + "):");

            if (minuto == null || minuto.trim().isEmpty()) return null;

            Gol gol = new Gol();
            gol.setId(idGol.trim());
            gol.setJugador(jugador);
            gol.setMinuto(minuto.trim());
            gol.setPartido(partido);

            return gol;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(parentComponent, "Error al registrar gol: " + e.getMessage());
            return null;
        }
    }

    public Jugador buscarJugadorID(String idJugador) throws Exception {
        try {
            Jugador jugador = em.find(Jugador.class, idJugador);
            if (jugador == null) {
                throw new Exception("Jugador con ID " + idJugador + " no encontrado.");
            }
            return jugador;
        } catch (Exception e) {
            throw new Exception("Error al buscar jugador: " + e.getMessage(), e);
        }
    }

    public EntityManager getEntityManager() {
        return this.em;
    }
    // Cerrar recursos
    public void cerrarRecursos() {
        if(em != null && em.isOpen()){
            em.close();
        }
    }
}