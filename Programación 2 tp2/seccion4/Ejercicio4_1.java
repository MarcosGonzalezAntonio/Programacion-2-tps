package seccion4;

import java.util.HashMap;

public class Ejercicio4_1 {
    public static void main(String[] args) {
        // Crea un HashMap que asocie identificadores de usuario con sus nombres
        HashMap<Integer, String> usuarios = new HashMap<>();

        // Utiliza put() para agregar nuevas entradas
        usuarios.put(1, "Alice");
        usuarios.put(2, "Bob");
        usuarios.put(3, "Charlie");

        System.out.println("Mapa original: " + usuarios);

        // Recupera un nombre pasando su identificador a get()
        String nombre = usuarios.get(2);
        System.out.println("Usuario con ID 2: " + nombre);

        // Actualiza un nombre existente empleando replace()
        usuarios.replace(2, "Robert");
        System.out.println("Mapa después de actualizar ID 2: " + usuarios);

        // Utiliza remove() para eliminar un registro
        usuarios.remove(3);
        System.out.println("Mapa después de eliminar ID 3: " + usuarios);
    }
}
