package seccion2;

import java.util.stream.Stream;

public class EjerciciosSeccion2 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 2.1 ---");
        // Creación y Extracción
        long count = Stream.of(2, 5, 3, 3, 6, 2, 4)
                .distinct()  // eliminar duplicados
                .skip(1)     // saltar el primer elemento
                .limit(3)    // quedarse con los tres siguientes
                .count();    // número total de elementos resultantes
        
        System.out.println("Número total de elementos resultantes: " + count);

        System.out.println("\n--- Ejercicio 2.2 ---");
        // Filtrado y Procesamiento Intermedio
        long countMayoresA3 = Stream.of(1, 4, 5, 2, 6, 3, 8)
                .filter(s -> s > 3) // quedarse con los mayores a 3
                .peek(n -> System.out.println("Elemento procesado por peek: " + n)) // imprimir valores mientras fluyen
                .count(); // desencadenar la ejecución
        
        System.out.println("Total de elementos mayores a 3: " + countMayoresA3);
    }
}
