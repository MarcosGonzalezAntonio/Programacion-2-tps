package seccion3;

import java.util.stream.Stream;
import java.util.Arrays;
import java.util.List;
import java.util.Comparator;

public class EjerciciosSeccion3 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 3.1 ---");
        // Transformación con Map
        System.out.println("Nombres en mayúsculas:");
        Stream.of("Juan", "Maria", "Ana")
                .map(s -> s.toUpperCase())
                .forEach(System.out::println);

        System.out.println("\n--- Ejercicio 3.2 ---");
        // Map a tipos primitivos
        int sumaLetras = Stream.of("Juan", "Maria", "Ana")
                .mapToInt(s -> s.length())
                .sum();
        System.out.println("Suma de todas las letras: " + sumaLetras);

        System.out.println("\n--- Ejercicio 3.3 ---");
        // Aplanamiento con flatMap
        List<List<String>> datos = Arrays.asList(
                Arrays.asList("Juan", "Pedro", "Roberto"),
                Arrays.asList("Maria", "Ana", "Luisa")
        );
        
        long nombresMasDe4 = datos.stream()
                .flatMap(l -> l.stream()) // Aplanar sublistas
                .filter(nombre -> nombre.length() > 4) // Filtrar por más de 4 caracteres
                .count(); // Contar total
        System.out.println("Cantidad de nombres con más de 4 caracteres: " + nombresMasDe4);

        System.out.println("\n--- Ejercicio 3.4 ---");
        // Ordenación
        System.out.println("Cadenas ordenadas por orden natural:");
        Stream.of("Platano", "Kiwi", "Manzana", "Pera")
                .sorted() // Orden natural
                .forEach(System.out::println);
                
        System.out.println("\nCadenas ordenadas por longitud:");
        Stream.of("Platano", "Kiwi", "Manzana", "Pera")
                .sorted((a, b) -> a.length() - b.length()) // Orden por longitud
                .forEach(System.out::println);
    }
}
