import java.util.Random;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VectorWorker extends Thread {

    private int size;
    private int[] vector;

    // Formato de hora con milisegundos
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    public VectorWorker(int size, String name) {
        this.size = size;
        this.vector = new int[size];
        setName(name);
    }

    @Override
    public void run() {

        // Hora de inicio (para mostrar)
        String startTimestamp = LocalDateTime.now().format(formatter);

        // Tiempo de inicio en nanosegundos (para medir duración)
        long startNs = System.nanoTime();

        fillVector();
        int sum = sumElements();
        int sumSquares = sumSquares();
        double avg = (double) sum / size;

        // Tiempo de fin en nanosegundos
        long endNs = System.nanoTime();
        long durationNs = endNs - startNs;
        double durationMs = durationNs / 1_000_000.0;

        // Hora de finalización (para mostrar)
        String endTimestamp = LocalDateTime.now().format(formatter);

        // Imprimir resultados
        printResults(sum, sumSquares, avg, startTimestamp, endTimestamp, durationNs, durationMs);
    }

    // Un solo hilo imprime su bloque completo a la vez
    private synchronized static void printResultsBlock(String text) {
        System.out.print(text);
    }

    private void printResults(int sum, int sumSquares, double avg,
                              String startTimestamp, String endTimestamp,
                              long durationNs, double durationMs) {

        StringBuilder sb = new StringBuilder();

        sb.append("\n").append(getName())
                .append(": Iniciando cálculos a las ").append(startTimestamp).append("\n\n");

        sb.append(getName()).append(": Resultados\n");
        sb.append("Tamaño del vector: ").append(size).append("\n");
        sb.append("Suma: ").append(sum).append("\n");
        sb.append("Suma de cuadrados: ").append(sumSquares).append("\n");
        sb.append("Media: ").append(avg).append("\n\n");

        sb.append(getName())
                .append(": Finalizó a las ").append(endTimestamp).append("\n");

        sb.append(getName())
                .append(": Duración total = ").append(durationNs)
                .append(" ns (")
                .append(String.format("%.3f", durationMs))
                .append(" ms)\n\n");

        printResultsBlock(sb.toString());
    }

    private void fillVector() {
        Random r = new Random();
        for (int i = 0; i < size; i++) {
            vector[i] = r.nextInt(100);
        }
    }

    private int sumElements() {
        int sum = 0;
        for (int n : vector) sum += n;
        return sum;
    }

    private int sumSquares() {
        int sum = 0;
        for (int n : vector) sum += n * n;
        return sum;
    }
}
