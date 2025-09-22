package models;

public class Jugador {
    private final int id;
    private String nombre;
    private String alias;
    private int ranking;
    private int edad;

    // cada Jugador pertenece a UN Equipo
    private Equipo equipo; // puede ser null mientras no esté asignado

    public Jugador(int id, String nombre, String alias, int ranking, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.alias = alias;
        this.ranking = ranking;
        this.edad = edad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getAlias() { return alias; }
    public int getRanking() { return ranking; }
    public int getEdad() { return edad; }
    public Equipo getEquipo() { return equipo; }

    /* paquete (o public) para mantener en sync con Equipo */
    void setEquipo(Equipo equipo) { this.equipo = equipo; }

    @Override public String toString() {
        return "Jugador{id=" + id + ", alias='" + alias + "'}";
    }
}
