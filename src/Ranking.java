import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Tabla de mejores jugadores, guardada en el archivo puntajes.txt (una línea "nombre;puntaje;nivel" por partida). */
public final class Ranking {

    private static final Path ARCHIVO = Path.of("puntajes.txt");

    public record Registro(String nombre, double puntaje, int nivel) {}

    private Ranking() {}

    /** Agrega la partida del jugador al archivo. */
    public static void guardar(Jugador j) throws IOException {
        String linea = j.getNombre() + ";" + j.getPuntaje() + ";" + j.getNivel() + System.lineSeparator();
        Files.writeString(ARCHIVO, linea, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    /** Devuelve los n mejores registros, de mayor a menor puntaje. */
    public static List<Registro> mejores(int n) throws IOException {
        List<Registro> registros = new ArrayList<>();
        if (!Files.exists(ARCHIVO)) return registros;

        for (String linea : Files.readAllLines(ARCHIVO)) {
            String[] partes = linea.split(";");
            try {
                registros.add(new Registro(partes[0], Double.parseDouble(partes[1]), Integer.parseInt(partes[2])));
            } catch (RuntimeException e) {
                // Línea dañada o editada a mano: se ignora en lugar de romper la tabla
            }
        }
        registros.sort(Comparator.comparingDouble(Registro::puntaje).reversed());
        return registros.subList(0, Math.min(n, registros.size()));
    }
}
