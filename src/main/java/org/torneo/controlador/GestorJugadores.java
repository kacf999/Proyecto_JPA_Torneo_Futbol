package org.torneo.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import org.torneo.modelo.Equipo;
import org.torneo.modelo.Gol;
import org.torneo.modelo.Jugador;
import org.torneo.modelo.Posicion;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GestorJugadores {
    private EntityManager em;

    public GestorJugadores(EntityManagerFactory emf) {
        this.em = emf.createEntityManager();
    }

    //modulo alta jugador
    public void agregarJugador(String id, String nombre, String id_equipo, String posicion, LocalDate fechaNacimiento) throws Exception {
        em.getTransaction().begin();
        try {
            // Verificar ID
            Jugador jugadorExistente = em.find(Jugador.class, id);
            if (jugadorExistente != null) {
                throw new Exception("El jugador con el ID " + id + " ya existe.");
            }

            // Verificar equipo
            Equipo equipo = em.find(Equipo.class, id_equipo);
            if (equipo == null) {
                throw new Exception("El equipo con el ID " + id_equipo + " no existe.");
            }

            // Verificar posición
            Posicion pos = em.find(Posicion.class, posicion);
            if (pos == null) {
                throw new Exception("La posición con ID " + posicion + " no existe.");
            }

            // Crear nuevo jugador
            List<Gol> goles = new ArrayList<>();
            Jugador nuevoJugador = new Jugador(id, nombre, equipo, pos, fechaNacimiento, goles);
            em.persist(nuevoJugador);

            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al agregar jugador: " + e.getMessage(), e);
        }
    }


    public void eliminarJugador(String id) throws Exception {
        em.getTransaction().begin();
        try {
            Jugador jugador = em.find(Jugador.class, id);
            if (jugador == null) {
                throw new Exception("Jugador con ID " + id + " no encontrado.");
            }

            em.remove(jugador);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al eliminar jugador: " + e.getMessage(), e);
        }
    }



    public void modificarJugador(String id, String nuevoNombre, String nuevoIdEquipo, String nuevaPosicionId, String nuevaFechaNacimientoStr) throws Exception {
        em.getTransaction().begin();

        try {
            Jugador jugador = em.find(Jugador.class, id);
            if (jugador == null) {
                em.getTransaction().rollback();
                throw new Exception("Jugador con ID " + id + " no encontrado.");
            }

            if (nuevoNombre != null && !nuevoNombre.isBlank()) {
                jugador.setNombre(nuevoNombre);
            }

            if (nuevoIdEquipo != null && !nuevoIdEquipo.isBlank()) {
                Equipo equipo = em.find(Equipo.class, nuevoIdEquipo);
                if (equipo == null) {
                    em.getTransaction().rollback();
                    throw new Exception("Equipo con ID " + nuevoIdEquipo + " no encontrado.");
                }
                jugador.setEquipo(equipo);
            }

            if (nuevaPosicionId != null && !nuevaPosicionId.isBlank()) {
                Posicion posicion = em.find(Posicion.class, nuevaPosicionId);
                if (posicion == null) {
                    em.getTransaction().rollback();
                    throw new Exception("Posición con ID " + nuevaPosicionId + " no encontrada.");
                }
                jugador.setPosicion(posicion);
            }

            if (nuevaFechaNacimientoStr != null && !nuevaFechaNacimientoStr.isBlank()) {
                try {
                    LocalDate fechaNacimiento = LocalDate.parse(nuevaFechaNacimientoStr);
                    jugador.setFechaNacimiento(fechaNacimiento);
                } catch (Exception e) {
                    em.getTransaction().rollback();
                    throw new Exception("Formato de fecha inválido (esperado: YYYY-MM-DD).");
                }
            }

            em.merge(jugador);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al modificar jugador: " + e.getMessage(), e);
        }
    }

    public Jugador buscarJugador(String id) throws Exception {
        try {
            Jugador jugador = em.find(Jugador.class, id);

            if (jugador == null) {
                throw new Exception("Jugador con ID " + id + " no encontrado.");
            }

            return jugador;
        } catch (Exception e) {
            throw new Exception("Error al buscar jugador: " + e.getMessage(), e);
        }
    }


    public List<Jugador> mostrarJugadores()throws Exception {
        try {
            TypedQuery<Jugador> query = em.createQuery("SELECT j FROM Jugador j ORDER BY j.nombre", Jugador.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al obtener la lista de jugadores: " + e.getMessage(), e);
        }
    }


    public void cerrarRecursos() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}
