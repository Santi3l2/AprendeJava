/**
 * Estado del jugador durante la partida: nombre, nivel, vida y puntaje.
 * No imprime nada, así la misma clase sirve para la consola y para Swing.
 */
public class Jugador {

    public static final int VIDA_MAXIMA = 100;

    private final String nombre;
    private int nivel = 0;
    private int vida = VIDA_MAXIMA;
    private double puntaje = 0;

    public Jugador(String nombre) {
        // ';' es el separador del archivo de puntajes, no puede ir en el nombre
        this.nombre = nombre.replace(";", ",").trim();
    }

    public String getNombre()  { return nombre; }
    public int getNivel()      { return nivel; }
    public int getVida()       { return vida; }
    public double getPuntaje() { return puntaje; }

    public void subirNivel()              { nivel++; }
    public void sumarPuntaje(double pts)  { puntaje += pts; }
    public void perderVida(int cantidad)  { vida = Math.max(0, vida - cantidad); }
    public boolean estaVivo()             { return vida > 0; }

    @Override
    public String toString() {
        return String.format("%s  nivel: %d  vida: %d%%  puntaje: %.1f", nombre, nivel, vida, puntaje);
    }
}
