package gestioninventarios;

// Clase Electronico que hereda de Producto
// e implementa la interfaz Gestionable.
public class Electronico extends Producto implements Gestionable {

    // Atributo particular de los productos electrónicos.
    private int garantiaMeses;

    // Constructor de la clase.
    public Electronico(String codigo, String nombre,
                       double precio, int cantidad,
                       int garantiaMeses) {

        super(codigo, nombre, precio, cantidad);
        this.garantiaMeses = garantiaMeses;
    }

    // Implementación del método abstracto.
    @Override
    public void mostrarDetalles() {
        System.out.println("Tipo: Electronico");
        System.out.println("Garantia: " + garantiaMeses + " meses");
    }

    // Implementación del método de la interfaz.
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