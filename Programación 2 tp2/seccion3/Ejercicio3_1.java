package seccion3;

import java.util.HashSet;

public class Ejercicio3_1 {
    public static void main(String[] args) {
        // Instancia un HashSet de tipo Integer
        HashSet<Integer> conjunto = new HashSet<>();

        // Utiliza add() para intentar insertar el mismo número tres veces
        conjunto.add(42);
        conjunto.add(42);
        conjunto.add(42);

        // Verifica usando size() que solo se almacenó una vez
        System.out.println("Tamaño del conjunto después de insertar duplicados: " + conjunto.size());

        // Comprueba si un número existe usando contains()
        boolean contiene42 = conjunto.contains(42);
        System.out.println("¿El conjunto contiene el 42?: " + contiene42);

        // Elimínalo usando remove()
        conjunto.remove(42);
        System.out.println("Tamaño del conjunto después de eliminar el 42: " + conjunto.size());

        // Agregando otros elementos para observar el orden
        conjunto.add(10);
        conjunto.add(5);
        conjunto.add(20);
        conjunto.add(15);
        
        // Observa al imprimir que no se garantiza ningún orden
        System.out.println("Conjunto final (sin orden garantizado): " + conjunto);
    }
}
