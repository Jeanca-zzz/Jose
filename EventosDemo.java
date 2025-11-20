package eventosdemo;

/**
 * Clase principal que abre la ventana VentanaEventos.
 */
public class EventosDemo {

    public static void main(String[] args) {
        // Ejecutar la interfaz en el hilo de eventos de Swing
        java.awt.EventQueue.invokeLater(() -> {
            new VentanaEventos1().setVisible(true);
        });
    }
}
