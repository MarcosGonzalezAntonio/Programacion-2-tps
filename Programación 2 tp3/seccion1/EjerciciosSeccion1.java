package seccion1;

import java.util.function.*;
import java.util.*;

public class EjerciciosSeccion1 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 1.1 ---");
        // 1. Predicate<Integer> que devuelva true si un número es par
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("Es 4 par? " + esPar.test(4));
        System.out.println("Es 5 par? " + esPar.test(5));

        // 2. Function<String, Integer> que tome una cadena y devuelva su longitud
        Function<String, Integer> longitud = s -> s.length();
        System.out.println("Longitud de 'Programacion': " + longitud.apply("Programacion"));

        // 3. Consumer<Integer> que imprima el número recibido
        Consumer<Integer> imprimir = n -> System.out.println("Número recibido: " + n);
        imprimir.accept(42);

        // 4. Supplier<Double> que devuelva un número aleatorio
        Supplier<Double> aleatorio = () -> Math.random();
        System.out.println("Número aleatorio: " + aleatorio.get());


        System.out.println("\n--- Ejercicio 1.2 ---");
        // Ordenación con Comparator
        List<String> textos = Arrays.asList("Manzana", "Pera", "Platano", "Kiwi");
        // Modificamos la lista mutable
        List<String> textosModificables = new ArrayList<>(textos);
        
        textosModificables.sort((a, b) -> a.length() - b.length());
        System.out.println("Textos ordenados por longitud: " + textosModificables);


        System.out.println("\n--- Ejercicio 1.3 ---");
        // Variantes Primitivas
        ToIntFunction<String> longitudPrimitiva = s -> s.length();
        System.out.println("Longitud primitiva de 'Hola Mundo': " + longitudPrimitiva.applyAsInt("Hola Mundo"));

        IntPredicate esParPrimitivo = n -> n % 2 == 0;
        System.out.println("Es 10 par (primitivo)? " + esParPrimitivo.test(10));
    }
}
