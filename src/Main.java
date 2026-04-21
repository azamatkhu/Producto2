//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Producto p = new Producto("Producto", 100, 1);

        try {
            p.actualizarPrecio(300);
            p.actualizarPrecio(-1);
        } catch (PrecioInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}