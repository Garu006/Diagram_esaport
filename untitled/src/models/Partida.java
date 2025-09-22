package models;

import enums.EstadoPartida;

import java.time.LocalDate;
import java.time.LocalTime;

public class Partida {
    private final int id;
    private LocalDate fecha;
    private LocalTime hora;
    private String resultado;           // texto libre
    private EstadoPartida estado = EstadoPartida.PENDIENTE;

    // Relaciones
    private Juego juego;                // "usa"
    private Equipo equipoA;             // multiplicidad 2
    private Equipo equipoB;
    private Arbitro arbitro;            // "supervisa"
    private Torneo torneo;              // composición (owner)

    /* Solo Torneo debe crear Partidas (composición). */
    Partida(int id, Torneo torneo) {
        this.id = id;
        this.torneo = torneo;
    }

    /* usado por Torneo.eliminarPartida() */
    void _desvincularDeTorneo() { this.torneo = null; }

    public int getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHora() { return hora; }
    public String getResultado() { return resultado; }
    public EstadoPartida getEstado() { return estado; }
    public Juego getJuego() { return juego; }
    public Torneo getTorneo() { return torneo; }
    public Equipo getEquipoA() { return equipoA; }
    public Equipo getEquipoB() { return equipoB; }
    public Arbitro getArbitro() { return arbitro; }

    public void programar(LocalDate fecha, LocalTime hora, Juego juego) {
        this.fecha = fecha;
        this.hora = hora;
        this.juego = juego;
        this.estado = EstadoPartida.PENDIENTE;
        this.resultado = null;
    }

    /** Define los dos equipos (deben ser distintos). */
    public void setEquipos(Equipo a, Equipo b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Se requieren dos equipos.");
        }
        if (a == b) {
            throw new IllegalArgumentException("Los equipos deben ser distintos.");
        }
        this.equipoA = a;
        this.equipoB = b;
    }

    public void asignarArbitro(Arbitro arbitro) {
        this.arbitro = arbitro;
    }

    public void iniciar() {
        if (juego == null || equipoA == null || equipoB == null) {
            throw new IllegalStateException("Partida incompleta (juego y equipos requeridos).");
        }
        this.estado = EstadoPartida.EN_JUEGO;
    }

    public void finalizar(String resultado) {
        this.resultado = resultado;
        this.estado = EstadoPartida.FINALIZADA;
    }

    @Override public String toString() {
        return "Partida{id=" + id + ", estado=" + estado + "}";
    }
}
