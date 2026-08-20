import javax.swing.SwingUtilities;

/**
 * Proyecto Final - Curso Java (Coca-Cola Company)
 * Punto de arranque de la aplicacion.
 *
 * Autor: (agrega aqui tu nombre)
 * Curso: Java basico con Bloc de notas
 */
public class Main {
    public static void main(String[] args) {
        // Se ejecuta la interfaz grafica en el Event Dispatch Thread (buena practica en Swing)
        SwingUtilities.invokeLater(() -> {
            Bienvenida ventanaBienvenida = new Bienvenida();
            ventanaBienvenida.setVisible(true);
        });
    }
}
