package seccion5;

import java.util.Comparator;

// Clase separada que implementa Comparator
public class EmpleadoComparator implements Comparator<Empleado> {
    @Override
    public int compare(Empleado e1, Empleado e2) {
        // Orden personalizado: ordenar alfabéticamente por nombre
        return e1.getNombre().compareToIgnoreCase(e2.getNombre());
    }
}
