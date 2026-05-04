package seccion1;

public class TareaHilo extends Thread {
    private String nombre;

    public TareaHilo(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Hilo " + nombre + " - Número: " + i);
            try {
                // Pausa para simular trabajo y observar el intercalado de ejecución
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        // Se crean dos o tres instancias
        TareaHilo hilo1 = new TareaHilo("A");
        TareaHilo hilo2 = new TareaHilo("B");
        TareaHilo hilo3 = new TareaHilo("C");

        // Se solicita a la JVM que las ponga en ejecución concurrente
        hilo1.start();
        hilo2.start();
        hilo3.start();
    }
}
