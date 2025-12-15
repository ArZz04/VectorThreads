import java.util.logging.Level;
import java.util.logging.Logger;

public class Main {

    // Crear logger estático
    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        // Crear hilos
        VectorWorker v1 = new VectorWorker(10, "Vector-10");
        VectorWorker v2 = new VectorWorker(15, "Vector-15");

        // Ejecutar hilos
        v1.start();
        v2.start();

        try {
            v1.join();
            v2.join();
        } catch (InterruptedException e) {
            logger.log(Level.SEVERE, "Error en hilo", e);
        }
    }
}
