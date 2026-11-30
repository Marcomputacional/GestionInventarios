package gestioninventarios;

// Clase Alimento que hereda de Producto
// e implementa la interfaz Gestionable.
public class Alimento extends Producto implements Gestionable {

    // Atributo particular de los alimentos.
    private String fechaCaducidad;

    // Constructor de la clase.
    public Alimento(String codigo, String nombre,
                    double precio, int cantidad,
                    String fechaCaducidad) {

        super(codigo, nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    // Implementación del método abstracto.
    @Override
    public void mostrarDetalles() {
        System.out.println("Tipo: Alimento");
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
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
