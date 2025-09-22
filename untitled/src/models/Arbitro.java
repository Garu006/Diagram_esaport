package models;

public class Arbitro {
    private final int id;
    private String nombre;
    private int experiencia;       // años
    private String certificacion;  // texto
    private boolean activo;

    public Arbitro(int id, String nombre, int experiencia, String certificacion, boolean activo) {
        this.id = id;
        this.nombre = nombre;
        this.experiencia = experiencia;
        this.certificacion = certificacion;
        this.activo = activo;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getExperiencia() { return experiencia; }
    public String getCertificacion() { return certificacion; }
    public boolean isActivo() { return activo; }

    @Override public String toString() {
        return "Arbitro{id=" + id + ", nombre='" + nombre + "'}";
    }
}
