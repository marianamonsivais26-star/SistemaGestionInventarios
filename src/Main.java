import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que demuestra el polimorfismo tratando objetos de distintas
 * subclases mediante referencias del tipo abstracto Producto.
 */
public class Main {
    public static void main(String[] args) {
        List<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("ELE-01", "Audífonos inalámbricos", 1500.0, 10, 12));
        inventario.add(new Alimento("ALI-02", "Arroz 1 kg", 32.0, 40, "2027-05-01"));
        inventario.add(new Ropa("ROP-03", "Sudadera", 650.0, 15, "L"));

        System.out.println("=== INVENTARIO Y POLIMORFISMO ===");
        for (Producto producto : inventario) {
            producto.mostrarDetalles();
            System.out.printf("   Precio con 30%% de descuento solicitado: $%.2f%n",
                    producto.aplicarDescuento(30.0));
        }

        // Prueba adicional de actualización de stock
        Producto primero = inventario.get(0);
        primero.setCantidadStock(primero.getCantidadStock() - 2);
        System.out.println("\n=== ACTUALIZACIÓN DE STOCK ===");
        primero.mostrarDetalles();
    }
}