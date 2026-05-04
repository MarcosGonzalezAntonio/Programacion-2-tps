package seccion3;

import java.util.ArrayDeque;

public class Ejercicio3_2 {
    public static void main(String[] args) {
        // Crea una colección ArrayDeque
        ArrayDeque<String> deque = new ArrayDeque<>();

        // Agregando elementos al inicio y al final
        deque.addFirst("Inicio 1");
        deque.addLast("Fin 1");
        deque.addFirst("Inicio 2");
        deque.addLast("Fin 2");

        System.out.println("Deque después de agregar elementos: " + deque);

        // Recupera y elimina los elementos de los extremos
        String primerElemento = deque.removeFirst();
        String ultimoElemento = deque.removeLast();

        System.out.println("Elemento eliminado del inicio: " + primerElemento);
        System.out.println("Elemento eliminado del final: " + ultimoElemento);
        
        System.out.println("Deque final: " + deque);
    }
}
