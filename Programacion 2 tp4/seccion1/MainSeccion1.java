package seccion1;

public class MainSeccion1 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 1.1 ---");
        ejercicio1_1();
        
        System.out.println("\n--- Ejercicio 1.2 ---");
        ejercicio1_2();
        
        System.out.println("\n--- Ejercicio 1.3 ---");
        ejercicio1_3("abc");
        ejercicio1_3("0");
        ejercicio1_3("5");
    }

    public static void ejercicio1_1() {
        try {
            int num = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Mensaje del error: " + e.getMessage());
            System.out.println("Tipo de clase: " + e.getClass().getName());
        }
    }

    public static void ejercicio1_2() {
        try {
            int resultado = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Error matemático: " + e.getMessage());
        } finally {
            System.out.println("Limpieza final");
        }
    }

    public static void ejercicio1_3(String input) {
        try {
            int num = Integer.parseInt(input);
            int resultado = 100 / num;
            System.out.println("Resultado de 100 / " + num + " = " + resultado);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error de cálculo o conversión");
        }
    }
}
