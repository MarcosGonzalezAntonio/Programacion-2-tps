package seccion1;

public class TareaRunnable implements Runnable {
    private String nombre;

    public TareaRunnable(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Runnable " + nombre + " - Número: " + i);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        // Se crea la instancia de la clase que implementa Runnable
        TareaRunnable tarea1 = new TareaRunnable("Uno");
        TareaRunnable tarea2 = new TareaRunnable("Dos");

        // Se pasan como argumento al constructor de Thread
        Thread hilo1 = new Thread(tarea1);
        Thread hilo2 = new Thread(tarea2);

        // Se inician los hilos
        hilo1.start();
        hilo2.start();
    }
}
