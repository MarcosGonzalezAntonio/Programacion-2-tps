package GuiaEjercicios;

public class Reporte {

    // Ejercicio 2.1: Método sin retorno (void)
    public void generarEncabezado() {
        System.out.println("--- ENCABEZADO DEL REPORTE ---");
    }

    // Ejercicio 2.1: Método con retorno
    public String obtenerCuerpo() {
        // Obligatorio usar la palabra reservada 'return'
        return "Este es el cuerpo detallado del reporte con la información solicitada.";
    }

    // Ejercicio 2.3: Método con argumentos variables (var-args)
    public void imprimirSecciones(String... secciones) {
        System.out.println("Imprimiendo secciones:");
        
        // Secciones es tratado internamente como un arreglo (String[])
        if (secciones.length == 0) {
            System.out.println("(No se proporcionaron secciones)");
        } else {
            // Recorremos las secciones usando un bucle for-each
            for (String seccion : secciones) {
                System.out.println("- " + seccion);
            }
        }
    }
}
