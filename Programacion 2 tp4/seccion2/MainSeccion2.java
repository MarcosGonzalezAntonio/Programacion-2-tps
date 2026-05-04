package seccion2;

public class MainSeccion2 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 2.1 y 2.2 ---");
        
        try {
            registrarUsuario("Juan", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        
        try {
            registrarUsuario("", 20);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        
        try {
            registrarUsuario("Maria", 25);
            System.out.println("Usuario registrado correctamente.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
    }

    public static void registrarUsuario(String nombre, int edad) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar en blanco.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        // Lógica de registro (simulación)
    }
}
