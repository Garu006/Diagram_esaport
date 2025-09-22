package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo {
    private final int id;
    private String nombre;
    private LocalDate fechaCreacion;
    private String region;
    private int ranking;

    // Agregación: un Equipo tiene entre 3 y 5 Jugadores
    private final List<Jugador> jugadores = new ArrayList<>();

    public Equipo(int id, String nombre, LocalDate fechaCreacion, String region, int ranking) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = fechaCreacion;
        this.region = region;
        this.ranking = ranking;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public LocalDate getFechaCreacion() { return fechaCreacion; }
    public String getRegion() { return region; }
    public int getRanking() { return ranking; }
    public List<Jugador> getJugadores() { return Collections.unmodifiableList(jugadores); }

    public boolean addJugador(Jugador j) {
        if (j == null) return false;
        if (jugadores.size() >= 5) return false; // tope 5
        if (jugadores.contains(j)) return false;
        jugadores.add(j);
        j.setEquipo(this);
        return true;
    }

    public boolean removeJugador(Jugador j) {
        if (j == null) return false;
        if (jugadores.size() <= 3) return false; // mínimo 3
        boolean removed = jugadores.remove(j);
        if (removed) j.setEquipo(null);
        return removed;
    }

    @Override public String toString() {
        return "Equipo{id=" + id + ", nombre='" + nombre + "'}";
    }
}
