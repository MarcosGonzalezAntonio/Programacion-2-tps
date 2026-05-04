package seccion5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ejercicio5_1 {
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

        // Ordenar usando el orden natural (Comparable - por edad)
        Collections.sort(empleados);

        System.out.println("\nEmpleados ordenados por edad (orden natural):");
        for (Empleado e : empleados) {
            System.out.println(e);
        }
    }
}
