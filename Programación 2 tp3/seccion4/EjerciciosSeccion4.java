package seccion4;

import java.util.stream.Stream;
import java.util.Optional;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EjerciciosSeccion4 {

    static class Persona {
        private String dni;
        private String nombre;

        public Persona(String dni, String nombre) {
            this.dni = dni;
            this.nombre = nombre;
        }

        public String getDni() { return dni; }
        public String getNombre() { return nombre; }
    }
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 4.1 ---");
        // Comprobaciones lógicas
        boolean anyMatch = Stream.of(2, 5, 7, 3, 6, 2, 3).anyMatch(n -> n > 5);
        boolean allMatch = Stream.of(2, 5, 7, 3, 6, 2, 3).allMatch(n -> n > 5);
        boolean noneMatch = Stream.of(2, 5, 7, 3, 6, 2, 3).noneMatch(n -> n > 10);
        
        System.out.println("¿Hay algún número mayor a 5? " + anyMatch);
        System.out.println("¿Todos los números son mayores a 5? " + allMatch);
        System.out.println("¿Ningún número es mayor a 10? " + noneMatch);

        System.out.println("\n--- Ejercicio 4.2 ---");
        // Búsqueda y Clase Optional
        Optional<Integer> primerPar = Stream.of(1, 3, 5, 4, 6, 7)
                .filter(n -> n % 2 == 0)
                .findFirst();
        
        if (primerPar.isPresent()) {
            System.out.println("Primer número par encontrado: " + primerPar.get());
        } else {
            System.out.println("No se encontraron números pares.");
        }

        System.out.println("\n--- Ejercicio 4.3 ---");
        // Reducción
        Optional<Integer> sumaTotal = Stream.of(1, 2, 3, 4, 5)
                .reduce((a, b) -> a + b);
        
        if (sumaTotal.isPresent()) {
            System.out.println("Suma total de los elementos: " + sumaTotal.get());
        }

        System.out.println("\n--- Ejercicio 4.4 ---");
        // Reducción a Colección
        List<Integer> listaLimpia = Stream.of(1, 2, 2, 3, 4, 4, 5)
                .distinct()
                .collect(Collectors.toList());
        System.out.println("Lista de números sin duplicados: " + listaLimpia);

        Stream<Persona> flujoPersonas = Stream.of(
                new Persona("11111111", "Juan"),
                new Persona("22222222", "Maria"),
                new Persona("33333333", "Pedro")
        );
        
        Map<String, String> mapaPersonas = flujoPersonas
                .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));
        System.out.println("Mapa de personas (DNI -> Nombre): " + mapaPersonas);
    }
}
