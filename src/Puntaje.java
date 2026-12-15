import java.util.Random;

/** Reglas de puntuación del juego. */
public final class Puntaje {

    private static final Random RANDOM = new Random();

    private Puntaje() {}

    /** 10 puntos si tardas 60 s o menos; luego se resta 1 punto por cada 30 s extra (mínimo 1). */
    public static int porTiempo(long segundos) {
        if (segundos <= 60) return 10;
        return (int) Math.max(1, 10 - (segundos - 60) / 30);
    }

    /** Bono aleatorio de 0.5 a 5 (en pasos de 0.5). El nivel 0 no da bono. */
    public static double bono(int nivelDelTema) {
        if (nivelDelTema == 0) return 0;
        return (RANDOM.nextInt(10) + 1) * 0.5;
    }
}
