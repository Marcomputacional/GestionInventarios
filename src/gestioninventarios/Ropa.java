package gestioninventarios;

// Clase Ropa que hereda de Producto
// e implementa la interfaz Gestionable.
public class Ropa extends Producto implements Gestionable {

    // Atributo particular de la ropa.
    private String talla;

    // Constructor de la clase.
    public Ropa(String codigo, String nombre,
                double precio, int cantidad,
                String talla) {

        super(codigo, nombre, precio, cantidad);
        this.talla = talla;
    }

    // Implementación del método abstracto.
    @Override
    public void mostrarDetalles() {
        System.out.println("Tipo: Ropa");
        System.out.println("Talla: " + talla);
    }

    // Calcula el valor total del inventario.
    @Override
    public double calcularValorInventario() {
        return precio * cantidad;
    }

    // Actualiza la cantidad disponible.
    @Override
    public void actualizarCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
