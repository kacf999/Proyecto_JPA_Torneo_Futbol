package org.torneo.modelo;

import jakarta.persistence.*;

@Entity
@Table(name = "goles")
public class Gol {

    @Id
    @Column(name = "ID_GOL", length = 5)
    private String id;

    @ManyToOne
    @JoinColumn(name = "ID_PARTIDO", nullable = false)
    private Partido partido;

    @ManyToOne
    @JoinColumn(name = "ID_JUGADOR", nullable = false)
    private Jugador jugador;

    @Column(name = "MINUTO", nullable = false, length = 3)
    private String minuto;

    public Gol() {
    }

    public Gol(String id, Partido partido, Jugador jugador, String minuto) {
        this.id = id;
        this.partido = partido;
        this.jugador = jugador;
        this.minuto = minuto;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Partido getPartido() {
        return partido;
    }

    public void setPartido(Partido partido) {
        this.partido = partido;
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void setJugador(Jugador jugador) {
        this.jugador = jugador;
    }

    public String getMinuto() {
        return minuto;
    }

    public void setMinuto(String minuto) {
        this.minuto = minuto;
    }
}
