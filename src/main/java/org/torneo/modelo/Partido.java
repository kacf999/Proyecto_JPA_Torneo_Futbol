package org.torneo.modelo;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "partidos")
public class Partido {

    @Id
    @Column(name = "ID_PARTIDO", length = 5)
    private String id;

    @ManyToOne
    @JoinColumn(name = "ID_EQUIPO_LOCAL", nullable = false)
    private Equipo equipoLocal;

    @ManyToOne
    @JoinColumn(name = "ID_EQUIPO_VISITANTE", nullable = false)
    private Equipo equipoVisitante;

    @Column(name = "GOLES_LOCAL")
    private Integer golesLocal;

    @Column(name = "GOLES_VISITANTE")
    private Integer golesVisitante;

    @Column(name = "FECHA_PARTIDO", nullable = false)
    private LocalDate fecha;

    @OneToMany(mappedBy = "partido")
    private List<Gol> goles = new ArrayList<>();

    public Partido() {
    }

    public Partido(String id, Equipo equipoLocal, Equipo equipoVisitante, Integer golesLocal, Integer golesVisitante, LocalDate fecha, List<Gol> goles) {
        this.id = id;
        this.equipoLocal = equipoLocal;
        this.equipoVisitante = equipoVisitante;
        this.golesLocal = golesLocal;
        this.golesVisitante = golesVisitante;
        this.fecha = fecha;
        this.goles = goles;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Equipo getEquipoLocal() {
        return equipoLocal;
    }

    public void setEquipoLocal(Equipo equipoLocal) {
        this.equipoLocal = equipoLocal;
    }

    public Equipo getEquipoVisitante() {
        return equipoVisitante;
    }

    public void setEquipoVisitante(Equipo equipoVisitante) {
        this.equipoVisitante = equipoVisitante;
    }

    public Integer getGolesLocal() {
        return golesLocal;
    }

    public void setGolesLocal(Integer golesLocal) {
        this.golesLocal = golesLocal;
    }

    public Integer getGolesVisitante() {
        return golesVisitante;
    }

    public void setGolesVisitante(Integer golesVisitante) {
        this.golesVisitante = golesVisitante;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public List<Gol> getGoles() {
        return goles;
    }

    public void setGoles(List<Gol> goles) {
        this.goles = goles;
    }
}
