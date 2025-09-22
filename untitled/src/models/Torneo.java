package models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Composición: Torneo compone Partidas. */
public class Torneo {
    private final int id;
    private String nombre;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private double premio;

    private final List<Partida> partidas = new ArrayList<>();

    public Torneo(int id, String nombre, LocalDate fechaInicio, LocalDate fechaFin, double premio) {
        this.id = id;
        this.nombre = nombre;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.premio = premio;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public double getPremio() { return premio; }
    public List<Partida> getPartidas() { return Collections.unmodifiableList(partidas); }

    /** Fábrica de Partida que garantiza la composición. */
    public Partida crearPartida(int partidaId) {
        Partida p = new Partida(partidaId, this);
        partidas.add(p);
        return p;
    }

    /** El Torneo es dueño de sus partidas. */
    public boolean eliminarPartida(Partida p) {
        if (p == null) return false;
        boolean ok = partidas.remove(p);
        if (ok) p._desvincularDeTorneo();
        return ok;
    }

    @Override public String toString() {
        return "Torneo{id=" + id + ", nombre='" + nombre + "'}";
    }
}
