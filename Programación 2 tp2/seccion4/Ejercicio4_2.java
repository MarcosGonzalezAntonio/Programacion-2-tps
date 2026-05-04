package seccion4;

import java.util.TreeMap;

public class Ejercicio4_2 {
    public static void main(String[] args) {
        // Instancia un TreeMap
        TreeMap<Integer, String> usuarios = new TreeMap<>();

        // Insertar elementos en orden desordenado de claves
        usuarios.put(3, "Charlie");
        usuarios.put(1, "Alice");
        usuarios.put(4, "Diana");
        usuarios.put(2, "Bob");

        System.out.println("Recorriendo las claves del TreeMap (automáticamente ordenadas):");
        
        // Utiliza keySet() para obtener todas las claves y recórrelas
        for (Integer id : usuarios.keySet()) {
            System.out.println("ID: " + id + " - Nombre: " + usuarios.get(id));
        }
    }
}
