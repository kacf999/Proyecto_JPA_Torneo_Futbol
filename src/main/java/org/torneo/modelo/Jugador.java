package org.torneo.modelo;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "jugadores")
public class Jugador {

    @Id
    @Column(name = "ID_JUGADOR", length = 5)
    private String id;

    @Column(name = "NOMBRE", nullable = false, length = 30)
    private String nombre;

    @ManyToOne
    @JoinColumn(name = "ID_EQUIPO", nullable = false)
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "ID_POSICION", nullable = false)
    private Posicion posicion;

    @Column(name = "FECHA_NACIMIENTO", nullable = false)
    private LocalDate fechaNacimiento;

    @OneToMany (mappedBy = "jugador")
    private List<Gol> goles = new ArrayList<Gol>();

    public Jugador() {
    }

    public Jugador(String id, String nombre, Equipo equipo, Posicion posicion, LocalDate fechaNacimiento, List<Gol> goles) {
        this.id = id;
        this.nombre = nombre;
        this.equipo = equipo;
        this.posicion = posicion;
        this.fechaNacimiento = fechaNacimiento;
        this.goles = goles;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public void setEquipo(Equipo equipo) {
        this.equipo = equipo;
    }

    public Posicion getPosicion() {
        return posicion;
    }

    public void setPosicion(Posicion posicion) {
        this.posicion = posicion;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public List<Gol> getGoles() {
        return goles;
    }

    public void setGoles(List<Gol> goles) {
        this.goles = goles;
    }
}
