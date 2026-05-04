package seccion3;

public class Producto {
    private double precio;

    public Producto(double precio) {
        if (precio <= 0) {
            throw new ProductoInvalidoException("El precio debe ser mayor a cero.");
        }
        this.precio = precio;
        System.out.println("Producto creado con precio: " + precio);
    }
}
