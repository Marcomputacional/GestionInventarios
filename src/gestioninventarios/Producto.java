package gestioninventarios;

// Clase abstracta que representa las características
// comunes de todos los productos.
public abstract class Producto {

    // Atributos comunes de los productos.
    protected String codigo;
    protected String nombre;
    protected double precio;
    protected int cantidad;

    // Constructor para inicializar los atributos.
    public Producto(String codigo, String nombre,
                    double precio, int cantidad) {

        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Método para mostrar la información del producto.
    public void mostrarInformacion() {

        System.out.println("Codigo: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
    }

    // Método abstracto que deberán implementar
    // las clases derivadas.
    public abstract void mostrarDetalles();
}
