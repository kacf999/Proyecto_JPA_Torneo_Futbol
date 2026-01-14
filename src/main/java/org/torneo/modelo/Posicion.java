package org.torneo.modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "posiciones")
public class Posicion {

    @Id
    @Column(name = "ID_POSICION", length = 5)
    private String id;

    @Column(name = "NOMBRE", nullable = false, length = 20)
    private String nombre;

    @OneToMany(mappedBy = "posicion")
    private List<Jugador> jugadores = new ArrayList<Jugador>();

    public Posicion() {}

    public Posicion(String id, String nombre, List<Jugador> jugadores) {
        this.id = id;
        this.nombre = nombre;
        this.jugadores = jugadores;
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

    public List<Jugador> getJugadores() {
        return jugadores;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
    }
}
