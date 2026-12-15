/** Prueba rápida del verificador. Ejecutar con: java -ea -cp out VerificadorTest */
public class VerificadorTest {

    public static void main(String[] args) {
        String[] correctas = {
            "System.out.println(\"Hola mundo!\");",
            """
            int numero = 10;
            String lenguaje = "Java";
            System.out.println(numero + " " + lenguaje);""",
            """
            int edad = 18;
            if (edad >= 18) {
                System.out.println("Mayor de edad");
            } else {
                System.out.println("Menor de edad");
            }""",
            """
            for (int i = 1; i <= 5; i++) {
                System.out.println(i);
            }"""
        };

        for (int i = 0; i < correctas.length; i++) {
            var errores = Temas.TODOS.get(i).verificar(correctas[i]);
            assert errores.isEmpty() : "Tema " + i + " rechazó una respuesta correcta: " + errores;
        }

        // Respuestas incorrectas deben dar pistas
        assert !Temas.TODOS.get(0).verificar("System.out.println(\"Hola mundo!\")").isEmpty(); // falta el ;
        assert !Temas.TODOS.get(2).verificar("""
            int edad = 18;
            if (edad >= 18) { System.out.println("Menor de edad"); }
            else { System.out.println("Mayor de edad"); }""").isEmpty();
        assert !Temas.TODOS.get(3).verificar("for (int i = 0; i < 5; i++) { System.out.println(i); }").isEmpty();

        assert Puntaje.porTiempo(30) == 10 && Puntaje.porTiempo(120) == 8 && Puntaje.porTiempo(9999) == 1;
        assert Puntaje.bono(0) == 0;
        for (int i = 0; i < 100; i++) {
            double b = Puntaje.bono(1);
            assert b >= 0.5 && b <= 5;
        }
        System.out.println("Todas las pruebas pasaron.");
    }
}
