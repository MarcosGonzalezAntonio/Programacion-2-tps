package seccion4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MainSeccion4 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 4.1: Try-with-resources ---");
        
        // Este bloque asume que personas.txt existe en la raíz del proyecto.
        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
            String linea;
            System.out.println("Contenido del archivo:");
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Ocurrió un error al procesar el archivo: " + e.getMessage());
        }
    }
}
