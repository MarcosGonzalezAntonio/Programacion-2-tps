package seccion5;

// Clase Empleado que implementa Comparable
public class Empleado implements Comparable<Empleado> {
    private String nombre;
    private int edad;

    public Empleado(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    // Orden natural: ordenar por edad
    @Override
    public int compareTo(Empleado otro) {
        return Integer.compare(this.edad, otro.edad);
    }

    @Override
    public String toString() {
        return "Empleado{nombre='" + nombre + "', edad=" + edad + "}";
    }
}
