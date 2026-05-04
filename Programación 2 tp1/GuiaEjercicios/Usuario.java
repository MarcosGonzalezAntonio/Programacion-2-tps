package GuiaEjercicios;

public class Usuario {
    private String nombre;
    private int edad;
    private String correo;
    private int telefono;

    // Ejercicio 2.2: Sobrecarga de constructores
    
    // 1. Constructor por defecto (sin parámetros)
    public Usuario() {
        this.nombre = "Desconocido";
        this.edad = 0;
    }

    // 2. Constructor que recibe solo el nombre
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.edad = 0;
    }

    // 3. Constructor que recibe nombre y edad
    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Ejercicio 2.2: Sobrecarga de métodos
    
    // 1. Método que actualiza solo el correo
    public void actualizarPerfil(String correo) {
        this.correo = correo;
        System.out.println("Perfil actualizado (solo correo): " + this.correo);
    }

    // 2. Método que actualiza correo y teléfono
    public void actualizarPerfil(String correo, int telefono) {
        this.correo = correo;
        this.telefono = telefono;
        System.out.println("Perfil actualizado (correo y teléfono): " + this.correo + ", " + this.telefono);
    }
    
    // Método auxiliar para imprimir los datos y verificar la creación
    public void mostrarInfo() {
        System.out.println("Usuario: " + nombre + " | Edad: " + edad);
    }
}
