import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Un tema del juego: su teoría, un ejemplo, el reto y las reglas para revisar la respuesta.
 *
 * @param titulo         nombre que aparece en el menú
 * @param nivelRequerido nivel mínimo del jugador para entrar
 * @param explicacion    teoría breve
 * @param ejemplo        código de ejemplo con la misma estructura que el reto
 * @param reto           lo que el usuario debe escribir
 * @param reglas         cada regla que falle se convierte en una pista para el usuario
 */
public record Tema(String titulo, int nivelRequerido, String explicacion,
                   String ejemplo, String reto, List<Regla> reglas) {

    /** Una expresión regular que el código debe cumplir y la pista que se muestra si no la cumple. */
    public record Regla(String regex, String pista) {}

    /**
     * Revisa el código escrito por el usuario.
     * @return lista de pistas; vacía si el código es correcto
     */
    public List<String> verificar(String codigo) {
        List<String> errores = new ArrayList<>();

        // shortcut: cuenta llaves sin ignorar las que estén dentro de textos "...", suficiente para estos retos
        long abiertas = codigo.chars().filter(c -> c == '{').count();
        long cerradas = codigo.chars().filter(c -> c == '}').count();
        if (abiertas != cerradas) {
            errores.add("Las llaves no están balanceadas: abriste " + abiertas + " '{' y cerraste " + cerradas + " '}'.");
        }

        for (Regla regla : reglas) {
            if (!Pattern.compile(regla.regex()).matcher(codigo).find()) {
                errores.add(regla.pista());
            }
        }
        return errores;
    }
}
