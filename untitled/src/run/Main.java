package run;

import enums.EstadoPartida;
import models.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

public class Main {

    /* ==== Generador simple de IDs ==== */
    private static int NEXT_ID = 1;
    private static int nextId() { return NEXT_ID++; }

    /* ==== Helpers de lectura y validación ==== */
    private static String readNonEmpty(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (!s.isBlank()) return s;
            System.out.println("  ⚠ Campo obligatorio. Intenta de nuevo.");
        }
    }
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  ⚠ Debe ser un entero."); }
        }
    }
    private static int readIntRange(Scanner sc, String prompt, int min, int max) {
        while (true) {
            int v = readInt(sc, prompt);
            if (v < min || v > max) {
                System.out.printf("  ⚠ Debe estar entre %d y %d.%n", min, max);
            } else return v;
        }
    }
    private static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Double.parseDouble(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  ⚠ Debe ser numérico (usa punto decimal)."); }
        }
    }
    private static LocalDate readDate(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt + " (yyyy-MM-dd): ");
            try { return LocalDate.parse(sc.nextLine().trim()); }
            catch (Exception e) { System.out.println("  ⚠ Formato inválido. Ej: 2025-09-10"); }
        }
    }
    private static LocalTime readTime(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt + " (HH:mm): ");
            try { return LocalTime.parse(sc.nextLine().trim()); }
            catch (Exception e) { System.out.println("  ⚠ Formato inválido. Ej: 18:30"); }
        }
    }
    private static boolean readYesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt + " (s/n): ");
            String s = sc.nextLine().trim().toLowerCase();
            if (s.startsWith("s")) return true;
            if (s.startsWith("n")) return false;
            System.out.println("  ⚠ Responde con s/n.");
        }
    }

    /* ==== Constructores interactivos ==== */
    private static Categoria crearCategoria(Scanner sc) {
        System.out.println("\n=== Categoría ===");
        String nombre = readNonEmpty(sc, "Nombre de categoría: ");
        String desc   = readNonEmpty(sc, "Descripción: ");
        return new Categoria(nextId(), nombre, desc);
    }

    private static Juego crearJuego(Scanner sc) {
        System.out.println("\n=== Juego ===");
        String nombre   = readNonEmpty(sc, "Nombre del juego: ");
        String version  = readNonEmpty(sc, "Versión: ");
        String dev      = readNonEmpty(sc, "Desarrollador: ");
        int maxPlayers  = readInt(sc, "Máx. jugadores (ej. 10): ");
        return new Juego(nextId(), nombre, version, dev, maxPlayers);
    }

    private static Equipo crearEquipo(Scanner sc, String etiqueta) {
        System.out.println("\n=== Equipo " + etiqueta + " ===");
        String nombre   = readNonEmpty(sc, "Nombre del equipo: ");
        LocalDate fcrea = readDate(sc, "Fecha de creación");
        String region   = readNonEmpty(sc, "Región (ej. NA/EU/LA): ");
        int ranking     = readInt(sc, "Ranking (entero): ");

        Equipo equipo = new Equipo(nextId(), nombre, fcrea, region, ranking);

        int cant = readIntRange(sc, "Cantidad de jugadores (3 a 5): ", 3, 5);
        for (int i = 1; i <= cant; i++) {
            System.out.println("  - Jugador #" + i);
            String jNombre = readNonEmpty(sc, "    Nombre real: ");
            String alias   = readNonEmpty(sc, "    Alias: ");
            int jRank      = readInt(sc,    "    Ranking: ");
            int edad       = readInt(sc,    "    Edad: ");
            equipo.addJugador(new Jugador(nextId(), jNombre, alias, jRank, edad));
        }
        return equipo;
    }

    private static Arbitro crearArbitro(Scanner sc) {
        System.out.println("\n=== Árbitro ===");
        String nombre = readNonEmpty(sc, "Nombre: ");
        int exp       = readInt(sc, "Años de experiencia: ");
        String cert   = readNonEmpty(sc, "Certificación: ");
        boolean activo = readYesNo(sc, "¿Está activo?");
        return new Arbitro(nextId(), nombre, exp, cert, activo);
    }

    private static Torneo crearTorneo(Scanner sc) {
        System.out.println("\n=== Torneo ===");
        String nombre  = readNonEmpty(sc, "Nombre del torneo: ");
        LocalDate ini  = readDate(sc, "Fecha inicio");
        LocalDate fin  = readDate(sc, "Fecha fin");
        double premio  = readDouble(sc, "Premio en USD (ej. 10000): ");
        return new Torneo(nextId(), nombre, ini, fin, premio);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1) Categoria y Juego
        Categoria categoria = crearCategoria(sc);
        Juego juego = crearJuego(sc);
        categoria.addJuego(juego); // pertenece

        // 2) Equipos A y B (con 3..5 jugadores)
        Equipo equipoA = crearEquipo(sc, "A");
        Equipo equipoB = crearEquipo(sc, "B");

        // 3) Árbitro
        Arbitro arbitro = crearArbitro(sc);

        // 4) Torneo (dueño de las Partidas) y creación de Partida
        Torneo torneo = crearTorneo(sc);
        Partida partida = torneo.crearPartida(nextId());

        // 5) Programar la Partida
        System.out.println("\n=== Programación de Partida ===");
        LocalDate fecha = readDate(sc, "Fecha de la partida");
        LocalTime hora  = readTime(sc, "Hora de la partida");
        partida.programar(fecha, hora, juego);   // 'usa' juego
        partida.setEquipos(equipoA, equipoB);    // exactamente 2
        partida.asignarArbitro(arbitro);         // supervisa

        // 6) Resumen inicial
        imprimirResumenTorneo(torneo);
        System.out.println("Estado partida: " + partida.getEstado());

        // 7) Iniciar y finalizar (opcional)
        if (readYesNo(sc, "¿Iniciar ahora la partida?")) {
            partida.iniciar();
            System.out.println("Estado: " + partida.getEstado());
        }
        if (readYesNo(sc, "¿Finalizar ahora la partida?")) {
            String res = readNonEmpty(sc, "Resultado (ej. 2-1 para Equipo A): ");
            partida.finalizar(res);
            System.out.println("Estado: " + partida.getEstado());
            System.out.println("Resultado final: " + partida.getResultado());
        }

        // 8) Demostración de composición (opcional)
        if (readYesNo(sc, "¿Eliminar la partida del torneo (demostración de COMPOSICIÓN)?")) {
            torneo.eliminarPartida(partida);
            System.out.println("Partidas restantes en torneo: " + torneo.getPartidas().size());
            System.out.println("Torneo de la partida eliminada: " + partida.getTorneo()); // debe ser null
        }

        System.out.println("\n✅ Proceso terminado. ¡Gracias!");
    }

    private static void imprimirResumenTorneo(Torneo t) {
        System.out.println("\n=== Resumen del Torneo ===");
        System.out.println("Nombre: " + t.getNombre());
        System.out.println("Fechas: " + t.getFechaInicio() + " a " + t.getFechaFin());
        System.out.println("Premio: $" + t.getPremio());
        System.out.println("Partidas: " + t.getPartidas().size());

        if (!t.getPartidas().isEmpty()) {
            Partida p = t.getPartidas().get(0);
            System.out.println(" - Partida #" + p.getId()
                    + " | Juego=" + p.getJuego().getNombre()
                    + " | Equipos=" + p.getEquipoA().getNombre() + " vs " + p.getEquipoB().getNombre()
                    + " | Árbitro=" + p.getArbitro().getNombre()
                    + " | Fecha/Hora=" + p.getFecha() + " " + p.getHora());
        }
        System.out.println("===========================\n");
    }
}
