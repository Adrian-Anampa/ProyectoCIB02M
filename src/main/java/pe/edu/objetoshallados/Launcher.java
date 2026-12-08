package pe.edu.objetoshallados;

/**
 * Punto de entrada para ejecutar desde IntelliJ con las dependencias de Maven.
 * JavaFX se inicia desde una clase normal para admitir el classpath del IDE.
 */
public final class Launcher {
    private Launcher() {}

    public static void main(String[] args) {
        App.main(args);
    }
}
