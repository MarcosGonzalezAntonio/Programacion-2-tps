package GuiaEjercicios;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS EJERCICIO 2.1 y 2.3: REPORTE ===");
        Reporte reporte = new Reporte();
        
        // 2.1 Prueba de método void (la acción se ejecuta dentro del método)
        reporte.generarEncabezado();
        
        // 2.1 Prueba de método con retorno (capturamos el valor devuelto)
        String cuerpoDevuelto = reporte.obtenerCuerpo();
        System.out.println("Cuerpo recibido: " + cuerpoDevuelto);
        
        // 2.3 Prueba de Var-args llamando al método con 3 argumentos
        System.out.println("\nLlamada a var-args con 3 argumentos:");
        reporte.imprimirSecciones("Introducción", "Desarrollo", "Conclusión");
        
        // 2.3 Prueba de Var-args llamando al método sin ningún argumento
        System.out.println("\nLlamada a var-args sin argumentos:");
        reporte.imprimirSecciones();


        System.out.println("\n=== PRUEBAS EJERCICIO 2.2: USUARIO ===");
        
        // Prueba de sobrecarga de constructores
        Usuario usuario1 = new Usuario(); // Llama al constructor por defecto
        Usuario usuario2 = new Usuario("Ana"); // Llama al que recibe String
        Usuario usuario3 = new Usuario("Carlos", 28); // Llama al que recibe String e int
        
        System.out.println("Usuarios creados con distintos constructores:");
        usuario1.mostrarInfo();
        usuario2.mostrarInfo();
        usuario3.mostrarInfo();
        
        // Prueba de sobrecarga de métodos
        System.out.println("\nActualizando perfiles (Sobrecarga de métodos):");
        usuario3.actualizarPerfil("carlos@ejemplo.com"); // Llama al de 1 parámetro
        usuario3.actualizarPerfil("carlos.nuevo@ejemplo.com", 123456789); // Llama al de 2 parámetros
    }
}
