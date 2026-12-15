import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Interfaz de consola de AprendeJAVA.
 * Toda la lógica vive en Jugador, Tema, Temas, Puntaje y Ranking;
 * al pasar a Swing solo hay que reemplazar esta clase.
 */
public class AprendeJava {

    private static final int DANIO_POR_ERROR = 25;   // vida que se pierde por cada intento fallido

    private final Scanner sc = new Scanner(System.in);
    private Jugador jugador;

    public static void main(String[] args) {
        new AprendeJava().iniciar();
    }

    private void iniciar() {
        System.out.println("===== AprendeJAVA =====");
        String nombre = "";
        while (nombre.isBlank()) {
            System.out.print("Ingresa tu nombre: ");
            nombre = sc.nextLine();
        }
        jugador = new Jugador(nombre);
        System.out.println("¡Bienvenido!!");

        // Menú principal: se repite hasta que el jugador salga o pierda toda su vida
        while (true) {
            System.out.println("\n" + jugador);
            System.out.println("1) Comenzar juego");
            System.out.println("2) Instrucciones");
            System.out.println("3) Tabla de mejores jugadores");
            System.out.println("4) Salir");

            switch (leerOpcion(1, 4)) {
                case 1 -> elegirTema();
                case 2 -> mostrarInstrucciones();
                case 3 -> mostrarRanking();
                case 4 -> { terminar("¡Hasta pronto!"); return; }
            }

            if (!jugador.estaVivo()) {
                terminar("GAME OVER: te quedaste sin vida.");
                return;
            }
        }
    }

    // ------------------------------------------------------------------ Menús

    private void elegirTema() {
        System.out.println("\nSeleccione un tema:");
        for (int i = 0; i < Temas.TODOS.size(); i++) {
            Tema t = Temas.TODOS.get(i);
            String candado = jugador.getNivel() < t.nivelRequerido() ? "  [bloqueado]" : "";
            System.out.printf("%d) %s (requiere nivel %d)%s%n", i + 1, t.titulo(), t.nivelRequerido(), candado);
        }
        System.out.println("0) Volver");

        int opcion = leerOpcion(0, Temas.TODOS.size());
        if (opcion == 0) return;

        Tema tema = Temas.TODOS.get(opcion - 1);
        if (jugador.getNivel() < tema.nivelRequerido()) {
            System.out.println("Necesitas nivel " + tema.nivelRequerido() + " para este tema. ¡Completa los anteriores!");
            return;
        }
        jugarTema(tema);
    }

    private void mostrarInstrucciones() {
        System.out.println("""

            ----- Instrucciones -----
            * Cada tema tiene una explicación, un ejemplo y un reto.
            * Escribe tu código línea por línea. Cuando termines presiona Enter en una línea vacía.
            * Si tu código es correcto subes de nivel y desbloqueas el siguiente tema.
            * Cada intento incorrecto te quita 25% de vida. Si llegas a 0% pierdes.
            * Puntaje: hasta 10 puntos según lo rápido que respondas,
              más un bono aleatorio de 0.5 a 5 en todos los temas excepto el nivel 0.
            * Repetir un tema ya superado sirve de práctica, pero no da puntos.""");
    }

    private void mostrarRanking() {
        try {
            List<Ranking.Registro> mejores = Ranking.mejores(10);
            System.out.println("\n----- Mejores jugadores -----");
            if (mejores.isEmpty()) System.out.println("Aún no hay partidas guardadas.");
            for (int i = 0; i < mejores.size(); i++) {
                Ranking.Registro r = mejores.get(i);
                System.out.printf("%2d. %-15s %6.1f pts  (nivel %d)%n", i + 1, r.nombre(), r.puntaje(), r.nivel());
            }
        } catch (IOException e) {
            System.out.println("No se pudo leer la tabla de puntajes: " + e.getMessage());
        }
    }

    // ------------------------------------------------------------------ Juego

    /** Muestra la teoría del tema y pide el código hasta que sea correcto, el jugador se rinda o pierda. */
    private void jugarTema(Tema tema) {
        System.out.println("\n===== " + tema.titulo() + " =====");
        System.out.println(tema.explicacion());
        System.out.println("Ejemplo:\n" + tema.ejemplo());
        System.out.println("RETO: " + tema.reto());

        while (true) {
            long inicio = System.nanoTime();
            String codigo = leerCodigo();
            long segundos = (System.nanoTime() - inicio) / 1_000_000_000;

            List<String> errores = tema.verificar(codigo);
            if (errores.isEmpty()) {
                premiar(tema, segundos);
                return;
            }

            // Retroalimentación: una pista por cada regla que no se cumplió
            System.out.println("\nTu código todavía no es correcto:");
            errores.forEach(e -> System.out.println("  [X] " + e));
            jugador.perderVida(DANIO_POR_ERROR);
            System.out.println("Vida: " + jugador.getVida() + "%");

            if (!jugador.estaVivo()) return;
            System.out.print("¿Intentar de nuevo? (s/n): ");
            if (!sc.nextLine().trim().equalsIgnoreCase("s")) return;
        }
    }

    /** Calcula y muestra los puntos; solo el tema del nivel actual sube de nivel y da puntos. */
    private void premiar(Tema tema, long segundos) {
        System.out.println("\n[OK] ¡Correcto! Tardaste " + segundos + " segundos.");

        if (tema.nivelRequerido() != jugador.getNivel()) {
            System.out.println("Este tema ya lo habías superado: buena práctica, pero no suma puntos.");
            return;
        }

        int ptsTiempo = Puntaje.porTiempo(segundos);
        double bono = Puntaje.bono(tema.nivelRequerido());
        jugador.sumarPuntaje(ptsTiempo + bono);
        jugador.subirNivel();

        System.out.printf("Puntos por tiempo: %d   Bono: %.1f   Total ganado: %.1f%n", ptsTiempo, bono, ptsTiempo + bono);
        System.out.println("¡Subiste al nivel " + jugador.getNivel() + "!");
        if (jugador.getNivel() >= Temas.TODOS.size()) {
            System.out.println("¡Completaste todos los temas! Eres oficialmente un programador Java principiante.");
        }
    }

    // ------------------------------------------------------------------ Entrada

    /** Lee líneas de código hasta que el usuario deje una línea vacía (Enter dos veces). */
    private String leerCodigo() {
        System.out.println("\nEscribe tu código (presiona Enter en una línea vacía para terminar):");
        StringBuilder codigo = new StringBuilder();
        while (true) {
            String linea = sc.nextLine();
            if (linea.isBlank()) {
                if (codigo.isEmpty()) continue; // aún no escribe nada: ignorar Enter accidentales
                break;
            }
            codigo.append(linea).append('\n');
        }
        return codigo.toString();
    }

    /** Pide un número entre min y max, repitiendo mientras la entrada no sea válida. */
    private int leerOpcion(int min, int max) {
        while (true) {
            System.out.print("Opción: ");
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                if (n >= min && n <= max) return n;
            } catch (NumberFormatException e) {
                // entrada no numérica: se vuelve a pedir
            }
            System.out.println("Opción inválida, elige entre " + min + " y " + max + ".");
        }
    }

    /** Guarda la partida en la tabla de mejores jugadores y despide al jugador. */
    private void terminar(String mensaje) {
        System.out.println("\n" + mensaje);
        System.out.println("Resultado final -> " + jugador);
        try {
            Ranking.guardar(jugador);
        } catch (IOException e) {
            System.out.println("No se pudo guardar tu puntaje: " + e.getMessage());
        }
    }
}
