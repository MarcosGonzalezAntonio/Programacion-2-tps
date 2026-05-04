package GuiaEjercicios;

/**
 * La clase CuentaBancaria representa una cuenta financiera básica.
 * Protege la integridad del saldo mediante encapsulación, evitando
 * modificaciones directas o inválidas.
 */
public class CuentaBancaria {

    // Los campos de estado se declaran private para evitar el acceso directo desde el exterior
    private String numeroCuenta;
    private double saldo;

    /**
     * Constructor para inicializar una nueva cuenta bancaria.
     * @param numeroCuenta El identificador único de la cuenta.
     */
    public CuentaBancaria(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = 0.0; // El saldo inicial siempre es cero
    }

    /**
     * Permite ingresar dinero a la cuenta de forma segura.
     * Incluye una validación para evitar depósitos con montos negativos.
     * 
     * @param monto La cantidad de dinero a depositar.
     */
    public void depositar(double monto) {
        if (monto > 0) {
            this.saldo += monto;
            System.out.println("Depósito exitoso. Nuevo saldo: $" + this.saldo);
        } else {
            // Se rechaza la operación si el monto es inválido
            System.out.println("Error: No se pueden depositar montos negativos o iguales a cero.");
        }
    }

    /**
     * Método accesor (Getter) para consultar el saldo disponible.
     * @return El saldo actual de la cuenta.
     */
    public double getSaldo() {
        return this.saldo;
    }
    
    /**
     * Método accesor (Getter) para obtener el número de cuenta.
     * @return El número de la cuenta bancaria.
     */
    public String getNumeroCuenta() {
        return this.numeroCuenta;
    }
}
