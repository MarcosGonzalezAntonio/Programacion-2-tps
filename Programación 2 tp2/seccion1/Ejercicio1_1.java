package seccion1;

public class Ejercicio1_1 {
    public static void main(String[] args) {
        // Crea un arreglo de enteros especificando un tamaño de 5 elementos
        int[] numeros = new int[5];

        // Asigna valores a cada posición
        numeros[0] = 10;
        numeros[1] = 20;
        numeros[2] = 30;
        numeros[3] = 40;
        numeros[4] = 50;

        // Actualiza el valor del tercer elemento (índice 2)
        numeros[2] = 35;

        // Recupera el último elemento utilizando el atributo length
        int ultimoElemento = numeros[numeros.length - 1];

        System.out.println("El tercer elemento actualizado es: " + numeros[2]);
        System.out.println("El último elemento es: " + ultimoElemento);
    }
}
