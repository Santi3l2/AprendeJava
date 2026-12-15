# AprendeJAVA

Juego de consola para aprender Java desde cero: cada tema tiene una explicación, un ejemplo y un reto que el programa revisa automáticamente.

Requisito: **JDK 17 o superior** (comprueba con `java -version` y `javac -version`).

---

## 1. Compilar y ejecutar desde la terminal

Abre una terminal **en la carpeta del proyecto** (la que contiene `src`) y ejecuta:

```
javac -d out src/*.java
java -cp out AprendeJava
```

- `javac -d out src/*.java` compila todos los archivos y guarda los `.class` en la carpeta `out`.
- `java -cp out AprendeJava` inicia el juego.

Prueba automática del revisor de código (opcional):

```
java -ea -cp out VerificadorTest
```

> Si los acentos se ven mal en Windows, ejecuta `chcp 65001` antes de iniciar el juego.

### Cómo responder en el juego

Escribe tu código línea por línea y, para enviarlo, presiona **Enter en una línea vacía** (Enter dos veces).
No dejes líneas en blanco en medio de tu código, porque se enviaría incompleto.

---

## 2. Abrir y ejecutar en NetBeans

El proyecto no trae archivos de configuración de NetBeans, así que se importa como proyecto con fuentes existentes:

1. Abre NetBeans y ve a **File → New Project...**
2. Elige **Java with Ant → Java Project with Existing Sources** y presiona **Next**.
   (Si no aparece "Java with Ant", NetBeans te ofrecerá activarlo: acepta.)
3. **Project Name:** `AprendeJava`. En **Project Folder** elige la carpeta del proyecto. Presiona **Next**.
4. En **Source Package Folders** presiona **Add Folder...** y selecciona la carpeta `src`. Presiona **Finish**.
5. Clic derecho sobre el proyecto → **Properties → Run**. En **Main Class** presiona **Browse...** y elige `AprendeJava`. Presiona **OK**.
6. Ejecuta con **F6** (o el botón verde ▶ **Run Project**).

El juego aparece en la ventana **Output** de NetBeans y ahí mismo puedes escribir tus respuestas.

> Para correr la prueba automática en NetBeans: clic derecho en `VerificadorTest.java` → **Run File**.

---

## Archivos

| Archivo | Qué hace |
|---|---|
| `src/AprendeJava.java` | Menús y juego en consola (punto de entrada) |
| `src/Temas.java` | Los temas: explicación, ejemplo, reto y reglas de revisión |
| `src/Tema.java` | Revisa el código del usuario y genera las pistas |
| `src/Jugador.java` | Nombre, nivel, vida y puntaje |
| `src/Puntaje.java` | Puntos por tiempo y bono aleatorio |
| `src/Ranking.java` | Tabla de mejores jugadores (`puntajes.txt`) |
| `src/VerificadorTest.java` | Prueba rápida del revisor |
