package seccion3;

public class MainSeccion3 {
    public static void main(String[] args) {
        System.out.println("--- Ejercicio 3.1: Excepción Checked ---");
        CuentaBancaria cuenta = new CuentaBancaria(100.0);
        try {
            cuenta.retirar(150.0);
        } catch (SaldoInsuficienteException e) {
            System.out.println("Error de retiro: " + e.getMessage());
        }

        System.out.println("\n--- Ejercicio 3.2: Excepción Unchecked ---");
        try {
            Producto producto = new Producto(-10.0);
        } catch (ProductoInvalidoException e) {
            System.out.println("Error de producto capturado: " + e.getMessage());
        }
        
        // Si descomentas la siguiente línea, el programa fallará deteniendo la ejecución, 
        // ya que el compilador no te obliga a envolver un RuntimeException en un try/catch:
        // Producto producto2 = new Producto(0); 
    }
}
