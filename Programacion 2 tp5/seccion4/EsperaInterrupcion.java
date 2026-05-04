package seccion4;

public class EsperaInterrupcion {
    public static void main(String[] args) {
        Thread hiloSecundario = new Thread(() -> {
            System.out.println("Hilo Secundario: Comenzando tarea larga...");
            try {
                // Simulamos una tarea que dura 10 segundos
                Thread.sleep(10000);
                System.out.println("Hilo Secundario: Tarea finalizada exitosamente.");
            } catch (InterruptedException e) {
                // Esta excepción ocurre si el hilo estaba bloqueado o en espera y recibe un interrupt()
                System.out.println("Hilo Secundario: ¡Fui interrumpido! Deteniendo la tarea...");
            }
        });

        hiloSecundario.start();

        try {
            System.out.println("Hilo Principal: Esperaré 3 segundos y luego interrumpiré la tarea...");
            Thread.sleep(3000);
            
            // Instamos a la JVM a detener el hilo secundario
            hiloSecundario.interrupt();
            
            // El hilo principal espera a que el hilo secundario finalice completamente su proceso (en este caso el catch)
            hiloSecundario.join(); 
            System.out.println("Hilo Principal: El hilo secundario ha finalizado por interrupción. Fin del programa.");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
