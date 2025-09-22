package models;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private final int id;
    private String nombre;
    private String descripcion;

    // 0..* Juegos pertenecen a una Categoría
    private final List<Juego> juegos = new ArrayList<>();

    public Categoria(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public List<Juego> getJuegos() { return juegos; }

    public void addJuego(Juego juego) {
        if (juego == null) return;
        if (!juegos.contains(juego)) {
            juegos.add(juego);
            juego.setCategoria(this); // sincroniza lado inverso
        }
    }

    public void removeJuego(Juego juego) {
        if (juego == null) return;
        if (juegos.remove(juego)) {
            juego.setCategoria(null);
        }
    }

    @Override public String toString() {
        return "Categoria{id=" + id + ", nombre='" + nombre + "'}";
    }
}
