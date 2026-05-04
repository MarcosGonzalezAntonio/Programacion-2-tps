package seccion3;

public class SincronizacionBloque {
    public static void main(String[] args) throws InterruptedException {
        ContadorBloqueSincronizado contador = new ContadorBloqueSincronizado();

        Runnable tarea = () -> {
            for (int i = 0; i < 20000; i++) {
                contador.incrementar();
            }
        };

        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);

        hilo1.start();
        hilo2.start();

        hilo1.join();
        hilo2.join();

        // El resultado volverá a ser correcto (40000)
        System.out.println("Valor final del contador (con bloque sincronizado): " + contador.getValor());
    }
}

class ContadorBloqueSincronizado {
    private int valor = 0;
    private final Object monitor = new Object();

    public void incrementar() {
        // En lugar de sincronizar el método entero, solo se sincroniza el bloque de la sección crítica
        synchronized (monitor) {
            valor++;
        }
    }

    public int getValor() {
        return valor;
    }
}
