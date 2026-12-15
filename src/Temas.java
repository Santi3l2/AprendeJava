import java.util.List;

/** Catálogo de temas del juego. Para agregar un tema basta con añadir otro Tema a la lista. */
public final class Temas {

    private Temas() {}

    // Expresión reutilizable para "System.out.println(" con espacios opcionales
    private static final String PRINTLN = "System\\.out\\.println\\s*\\(";

    public static final List<Tema> TODOS = List.of(

        // ---------------- Nivel 0 ----------------
        new Tema("Hola mundo!", 0,
            """
            "Hello world!!" es la primera forma en la que todos los programadores hemos empezado,
            ya que enseña cómo escribir en la consola.

            Para mostrar texto en la consola se usa:

              System.out.println("texto");

              - System.out  -> la salida de la consola
              - println     -> imprime el texto y salta de línea
              - El texto va entre comillas dobles y la instrucción termina con punto y coma (;)
            """,
            """
            System.out.println("Me gusta programar");
            """,
            "Escribe la instrucción que imprima: Hola mundo!",
            List.of(
                new Tema.Regla(PRINTLN + "\\s*\"(?i:hola mundo)!*\"\\s*\\)\\s*;",
                    "Falta imprimir el texto: System.out.println(\"Hola mundo!\");  (revisa comillas, paréntesis y ;)")
            )),

        // ---------------- Nivel 1 ----------------
        new Tema("Variables y tipos de datos", 1,
            """
            Una variable es una "caja" con nombre donde guardamos un dato.
            En Java siempre se indica el TIPO del dato antes del nombre:

              int     -> números enteros         int edad = 20;
              double  -> números con decimales   double precio = 9.99;
              String  -> texto (entre comillas) String nombre = "Ana";
              boolean -> verdadero o falso       boolean activo = true;

            Con el signo + puedes unir texto y variables dentro de println.
            """,
            """
            int edad = 20;
            String nombre = "Ana";
            System.out.println(nombre + " tiene " + edad + " años");
            """,
            """
            Escribe las instrucciones:
              - una variable int llamada numero con valor 10
              - una variable String llamada lenguaje con valor "Java"
              - imprime ambas variables con System.out.println""",
            List.of(
                new Tema.Regla("\\bint\\s+numero\\s*=\\s*10\\s*;",
                    "Declara el entero así: int numero = 10;"),
                new Tema.Regla("\\bString\\s+lenguaje\\s*=\\s*\"Java\"\\s*;",
                    "Declara el texto así: String lenguaje = \"Java\";  (String va con S mayúscula)"),
                new Tema.Regla(PRINTLN + "[^;]*\\bnumero\\b[^;]*\\)\\s*;",
                    "Imprime la variable numero con System.out.println(...)"),
                new Tema.Regla(PRINTLN + "[^;]*\\blenguaje\\b[^;]*\\)\\s*;",
                    "Imprime la variable lenguaje con System.out.println(...)")
            )),

        // ---------------- Nivel 2 ----------------
        new Tema("Condicionales", 2,
            """
            Un condicional permite que el programa tome decisiones.

              if (condición) {
                  // se ejecuta si la condición es verdadera
              } else {
                  // se ejecuta si es falsa
              }

            Operadores de comparación: ==  !=  >  <  >=  <=
            """,
            """
            int temperatura = 30;
            if (temperatura > 25) {
                System.out.println("Hace calor");
            } else {
                System.out.println("Hace frío");
            }
            """,
            """
            Escribe las instrucciones:
              - declara int edad = 18;
              - si edad es mayor o igual a 18 imprime "Mayor de edad"
              - si no, imprime "Menor de edad\"""",
            List.of(
                new Tema.Regla("\\bint\\s+edad\\s*=\\s*\\d+\\s*;",
                    "Declara la variable: int edad = 18;"),
                new Tema.Regla("\\bif\\s*\\(\\s*(edad\\s*>=\\s*18|18\\s*<=\\s*edad|edad\\s*>\\s*17)\\s*\\)",
                    "La condición debe ser: if (edad >= 18)"),
                new Tema.Regla("\\belse\\b",
                    "Falta el else para el caso contrario."),
                new Tema.Regla(PRINTLN + "\\s*\"Mayor de edad\"\\s*\\)\\s*;",
                    "Falta: System.out.println(\"Mayor de edad\");"),
                new Tema.Regla(PRINTLN + "\\s*\"Menor de edad\"\\s*\\)\\s*;",
                    "Falta: System.out.println(\"Menor de edad\");"),
                new Tema.Regla("\"Mayor de edad\"[\\s\\S]*\\belse\\b[\\s\\S]*\"Menor de edad\"",
                    "\"Mayor de edad\" va dentro del if y \"Menor de edad\" dentro del else.")
            )),

        // ---------------- Nivel 3 ----------------
        new Tema("Ciclos", 3,
            """
            Un ciclo repite instrucciones varias veces. El más común es el for:

              for (inicio; condición; incremento) {
                  // se repite mientras la condición sea verdadera
              }

              inicio     -> int i = 0       (se ejecuta una vez)
              condición  -> i < 3           (se revisa antes de cada vuelta)
              incremento -> i++             (suma 1 a i después de cada vuelta)
            """,
            """
            for (int i = 0; i < 3; i++) {
                System.out.println("Vuelta " + i);
            }
            """,
            """
            Escribe las instrucciones:
              - usa un ciclo for que imprima los números del 1 al 5, uno por línea""",
            List.of(
                new Tema.Regla("\\bfor\\s*\\(",
                    "Debes usar un ciclo for."),
                new Tema.Regla("\\bfor\\s*\\(\\s*int\\s+(\\w+)\\s*=\\s*1\\s*;\\s*\\1\\s*(<=\\s*5|<\\s*6)\\s*;\\s*(\\1\\s*\\+\\+|\\+\\+\\s*\\1|\\1\\s*\\+=\\s*1)\\s*\\)",
                    "Revisa el encabezado: for (int i = 1; i <= 5; i++)"),
                new Tema.Regla("\\bfor\\s*\\([^)]*\\)\\s*\\{?\\s*" + PRINTLN + "\\s*\\w+\\s*\\)\\s*;",
                    "Dentro del for imprime la variable: System.out.println(i);")
            ))
    );
}
