package seccion2;

import java.util.ArrayList;

public class Ejercicio2_1 {
    public static void main(String[] args) {
        // Crea un ArrayList de tipo String
        ArrayList<String> lista = new ArrayList<>();

        // Utiliza el método add() para agregar tres elementos
        lista.add("Elemento 1");
        lista.add("Elemento 2");
        lista.add("Elemento 3");

        System.out.println("Lista inicial: " + lista);

        // set() para actualizar el valor del segundo elemento
        lista.set(1, "Elemento 2 Actualizado");
        System.out.println("Lista después de set(): " + lista);

        // get() para recuperar el primer valor
        String primerValor = lista.get(0);
        System.out.println("Primer valor recuperado: " + primerValor);

        // remove() para eliminar el último
        lista.remove(lista.size() - 1);
        System.out.println("Lista después de remove() del último elemento: " + lista);
    }
}
