package gestioninventarios;

public class GestionInventarios {

    public static void main(String[] args) {

        // Creamos objetos de diferentes tipos de productos.
        Electronico computadora = new Electronico(
                "E001", "Computadora", 12000, 5, 12);

        Alimento leche = new Alimento(
                "A001", "Leche", 28, 20, "15/12/2026");

        Ropa camisa = new Ropa(
                "R001", "Camisa", 250, 10, "M");

        // Creamos un arreglo de tipo Producto.
        // Aquí aplicamos el polimorfismo.
        Producto[] inventario = {
            computadora,
            leche,
            camisa
        };

        // Recorremos todos los productos.
        for (Producto producto : inventario) {

            System.out.println("\n-----------------------------");

            // Método común heredado de Producto.
            producto.mostrarInformacion();

            // Cada clase ejecuta su propia versión
            // de mostrarDetalles().
            producto.mostrarDetalles();

            // Mostramos el valor total del inventario.
            Gestionable gestion = (Gestionable) producto;

            System.out.println(
                    "Valor del inventario: $"
                    + gestion.calcularValorInventario()
            );
        }
// Prueba de actualización de inventario.
System.out.println("\n--- Prueba de actualizacion ---");

leche.actualizarCantidad(15);

System.out.println("Nueva cantidad de leche: " + leche.cantidad);

System.out.println("Nuevo valor del inventario: $"
        + leche.calcularValorInventario());
        System.out.println("\nInventario procesado correctamente.");
    }
}
