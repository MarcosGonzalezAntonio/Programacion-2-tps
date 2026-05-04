package GuiaEjercicios;

/**
 * La clase SistemaGestor es la encargada de administrar las configuraciones 
 * principales y parámetros globales del sistema. 
 * Sirve como un punto central para la gestión de recursos compartidos.
 */
public class SistemaGestor {

    /* 
     * Bloque de configuración:
     * Aquí se definen las constantes y variables críticas que el 
     * sistema necesita para inicializarse y operar correctamente.
     * En este caso, establecemos el límite de conexiones concurrentes.
     */
    
    // Campo constante que define el límite de conexiones
    public static final int MAX_CONEXIONES = 10;

    /**
     * Imprime el valor máximo de conexiones permitidas por el sistema.
     */
    public void mostrarMaxConexiones() {
        // Accedemos a la constante directamente
        System.out.println("El número máximo de conexiones permitidas es: " + MAX_CONEXIONES);
    }
}
