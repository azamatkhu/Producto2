public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, int precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public void actualizarPrecio(double nuevoPrecio) throws PrecioInvalidoException {
        if (nuevoPrecio < 0){
            throw new PrecioInvalidoException("Precio negativo");
        }

        this.precio = nuevoPrecio;
        System.out.println("Precio actualizado! Nuevo precio: " + this.precio);
    }
}
