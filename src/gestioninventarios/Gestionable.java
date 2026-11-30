package gestioninventarios;

// Interfaz que define las operaciones
// que pueden realizar los productos.
public interface Gestionable {

    // Calcula el valor total de los productos
    // según su precio y cantidad.
    double calcularValorInventario();

    // Permite actualizar la cantidad disponible.
    void actualizarCantidad(int cantidad);

}