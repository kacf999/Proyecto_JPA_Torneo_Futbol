package org.torneo.controlador;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;
import org.torneo.modelo.Equipo;

import java.util.List;

public class GestorEquipos {
    private EntityManager em;

    public GestorEquipos(EntityManagerFactory emf) {
        this.em = emf.createEntityManager();
    }

    // 1. ALTA de equipo
    public void agregarEquipo(String id, String nombre) throws Exception {
        em.getTransaction().begin();
        try {
            // Verificar si el ID ya existe
            Equipo equipoExistente = em.find(Equipo.class, id);
            if (equipoExistente != null) {
                throw new Exception("Ya existe un equipo con ID: " + id);
            }

            Equipo nuevoEquipo = new Equipo();
            nuevoEquipo.setId(id);
            nuevoEquipo.setNombre(nombre);

            em.persist(nuevoEquipo);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al agregar equipo: " + e.getMessage(), e);
        }
    }

    // 2. BAJA de equipo
    public void eliminarEquipo(String id) throws Exception {
        em.getTransaction().begin();
        try {
            Equipo equipo = em.find(Equipo.class, id);
            if (equipo == null) {
                throw new Exception("No se encontró equipo con ID: " + id);
            }

            // Verificar si el equipo está relacionado con algún partido
            TypedQuery<Long> consultaRelacion = em.createQuery(
                    "SELECT COUNT(p) FROM Partido p WHERE p.equipoLocal.id = :id OR p.equipoVisitante.id = :id", Long.class);
            consultaRelacion.setParameter("id", equipo.getId());
            Long relacionados = consultaRelacion.getSingleResult();

            if (relacionados > 0) {
                throw new Exception("No se puede eliminar el equipo. Está relacionado con " + relacionados + " partido(s).");
            }

            em.remove(equipo);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al eliminar equipo: " + e.getMessage(), e);
        }
    }

    // 3. MODIFICAR equipo - MODIFICADO para recibir parámetros
    public void modificarEquipo(String id, String nuevoNombre) throws Exception {
        em.getTransaction().begin();
        try {
            Equipo equipo = em.find(Equipo.class, id);
            if (equipo == null) {
                throw new Exception("No se encontró equipo con ID: " + id);
            }

            if (nuevoNombre != null && !nuevoNombre.trim().isEmpty()) {
                equipo.setNombre(nuevoNombre);
                em.merge(equipo);
                em.getTransaction().commit();
            } else {
                em.getTransaction().rollback();
                throw new Exception("El nombre no puede estar vacío.");
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new Exception("Error al modificar equipo: " + e.getMessage(), e);
        }
    }

    // 4. BUSCAR equipo por ID
    public Equipo buscarEquipoPorId(String id) throws Exception {
        try {
            Equipo equipo = em.find(Equipo.class, id);
            if (equipo == null) {
                throw new Exception("No se encontró equipo con ID: " + id);
            }
            return equipo;
        } catch (Exception e) {
            throw new Exception("Error al buscar equipo: " + e.getMessage(), e);
        }
    }

    // 5. LISTAR todos los equipos
    public List<Equipo> listarEquipos() throws Exception {
        try {
            TypedQuery<Equipo> query = em.createQuery("SELECT e FROM Equipo e ORDER BY e.nombre", Equipo.class);
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error al listar equipos: " + e.getMessage(), e);
        }
    }

    // 6. BUSCAR equipos por nombre
    public List<Equipo> buscarEquiposPorNombre(String texto) throws Exception {
        try {
            TypedQuery<Equipo> query = em.createQuery(
                    "SELECT e FROM Equipo e WHERE e.nombre LIKE :texto ORDER BY e.nombre", Equipo.class);
            query.setParameter("texto", "%" + texto + "%");
            return query.getResultList();
        } catch (Exception e) {
            throw new Exception("Error en la búsqueda: " + e.getMessage(), e);
        }
    }

    public void cerrarRecursos() {
        if (em != null && em.isOpen()) {
            em.close();
        }
    }
}
