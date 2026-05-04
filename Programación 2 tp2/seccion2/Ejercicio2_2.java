package seccion2;

import java.util.LinkedList;
import java.util.List;

public class Ejercicio2_2 {
    public static void main(String[] args) {
        // Utiliza List.of() para crear una lista inmutable
        List<String> listaInmutable = List.of("A", "B", "C");

        // Intenta agregar un nuevo elemento para observar cómo se lanza UnsupportedOperationException
        try {
            listaInmutable.add("D");
        } catch (UnsupportedOperationException e) {
            System.out.println("Excepción capturada al intentar modificar lista inmutable: " + e.getClass().getSimpleName());
        }

        // Pasa esa lista al constructor de un LinkedList para crear una lista mutable
        LinkedList<String> listaMutable = new LinkedList<>(listaInmutable);

        // Realiza inserciones en el medio de la lista
        listaMutable.add(1, "A.5");
        listaMutable.add(3, "B.5");

        System.out.println("Lista mutable (LinkedList) después de inserciones en el medio: " + listaMutable);
    }
}
