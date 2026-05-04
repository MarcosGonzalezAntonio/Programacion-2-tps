package seccion5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio5_2 {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new Empleado("Zacarías", 45));
        empleados.add(new Empleado("Ana", 30));
        empleados.add(new Empleado("Pedro", 35));
        empleados.add(new Empleado("Beatriz", 25));

        System.out.println("Empleados sin ordenar:");
        for (Empleado e : empleados) {
            System.out.println(e);
        }

        // Ordenar usando el orden personalizado (Comparator - alfabéticamente)
        Collections.sort(empleados, new EmpleadoComparator());

        System.out.println("\nEmpleados ordenados alfabéticamente (orden personalizado):");
        for (Empleado e : empleados) {
            System.out.println(e);
        }
    }
}
