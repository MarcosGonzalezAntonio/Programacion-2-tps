package seccion4;

public class IdentidadPrioridad extends Thread {
    
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            // Se utiliza Thread.currentThread() para obtener la identidad del hilo que ejecuta
            System.out.println("Ejecutando hilo: " + Thread.currentThread().getName() + 
                               " | Prioridad: " + Thread.currentThread().getPriority() + 
                               " | Ciclo: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        IdentidadPrioridad hilo1 = new IdentidadPrioridad();
        IdentidadPrioridad hilo2 = new IdentidadPrioridad();
        
        hilo1.setName("Hilo-Baja-Prioridad");
        hilo2.setName("Hilo-Alta-Prioridad");

        // Asignamos la prioridad 1 y 10
        hilo1.setPriority(Thread.MIN_PRIORITY); // 1
        hilo2.setPriority(Thread.MAX_PRIORITY); // 10

        hilo1.start();
        hilo2.start();
        
        // Dependiendo del S.O. y del scheduler de Java, el hilo de mayor prioridad
        // tiende a recibir más tiempo de procesamiento o completarse antes.
    }
}
