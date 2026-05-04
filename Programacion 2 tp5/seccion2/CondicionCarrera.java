package seccion2;

public class CondicionCarrera {
    public static void main(String[] args) throws InterruptedException {
        Contador contador = new Contador();

        // Tarea que incrementará el contador miles de veces
        Runnable tarea = () -> {
            for (int i = 0; i < 20000; i++) {
                contador.incrementar();
            }
        };

        // Creamos dos hilos que compartirán el mismo contador
        Thread hilo1 = new Thread(tarea);
        Thread hilo2 = new Thread(tarea);

        hilo1.start();
        hilo2.start();

        // Esperamos a que ambos terminen
        hilo1.join();
        hilo2.join();

        // El resultado esperado debería ser 40000. Sin embargo, por la condición 
        // de carrera al modificar la variable 'valor' simultáneamente, será menor.
        System.out.println("Valor final del contador (con anomalía por condición de carrera): " + contador.getValor());
    }
}

class Contador {
    private int valor = 0;

    public void incrementar() {
        valor++; // Sección crítica
    }

    public int getValor() {
        return valor;
    }
}
