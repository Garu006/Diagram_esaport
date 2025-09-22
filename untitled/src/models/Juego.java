package models;

public class Juego {
    private final int id;
    private String nombre;
    private String version;
    private String desarrollador;
    private int maxJugadores;

    // cada Juego pertenece a UNA Categoria
    private Categoria categoria; // null si aún no asignado

    public Juego(int id, String nombre, String version, String desarrollador, int maxJugadores) {
        this.id = id;
        this.nombre = nombre;
        this.version = version;
        this.desarrollador = desarrollador;
        this.maxJugadores = maxJugadores;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getVersion() { return version; }
    public String getDesarrollador() { return desarrollador; }
    public int getMaxJugadores() { return maxJugadores; }
    public Categoria getCategoria() { return categoria; }

    /* paquete (o public) para mantener en sync con Categoria */
    void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override public String toString() {
        return "Juego{id=" + id + ", nombre='" + nombre + "'}";
    }
}
