package seccion1;

import java.util.Arrays;

public class Ejercicio1_2 {
    public static void main(String[] args) {
        // Crea un arreglo de tipo String con nombres desordenados
        String[] nombres = {"Carlos", "Ana", "Pedro", "Beatriz", "Zoe"};

        System.out.println("Nombres desordenados: " + Arrays.toString(nombres));

        // Ordena los elementos del arreglo en orden ascendente
        Arrays.sort(nombres);

        System.out.println("Nombres ordenados: " + Arrays.toString(nombres));

        // Busca la posición de un nombre específico
        String nombreABuscar = "Pedro";
        int posicion = Arrays.binarySearch(nombres, nombreABuscar);

        if (posicion >= 0) {
            System.out.println("El nombre '" + nombreABuscar + "' se encuentra en el índice: " + posicion);
        } else {
            System.out.println("El nombre '" + nombreABuscar + "' no se encontró en el arreglo.");
        }
    }
}
