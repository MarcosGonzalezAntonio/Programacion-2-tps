package seccion3;

public class SincronizacionMetodo {
    public static void main(String[] args) throws InterruptedException {
        ContadorSincronizado contador = new ContadorSincronizado();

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

        // El resultado siempre será exactamente 40000, resolviendo la condición de carrera
        System.out.println("Valor final del contador (con método sincronizado): " + contador.getValor());
    }
}

class ContadorSincronizado {
    private int valor = 0;

    // Se agrega 'synchronized' al método
    // El hilo adquiere el monitor del objeto y bloquea el acceso a otros hilos
    public synchronized void incrementar() {
        valor++; 
    }

    public int getValor() {
        return valor;
    }
}
