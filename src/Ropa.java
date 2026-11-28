/**
 * Subclase de Producto para prendas de vestir.
 * Incluye talla y calcula precio final con 16% de IVA.
 */
public class Ropa extends Producto {
    private String talla;

    public Ropa(String codigo, String nombre, double precioBase, int cantidadStock, String talla) {
        super(codigo, nombre, precioBase, cantidadStock);
        this.talla = talla;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase * 1.16;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double total = calcularPrecioFinal();
        return total - (total * (porcentaje / 100.0));
    }

    @Override
    public void mostrarDetalles() {
        System.out.printf("[Ropa] %s (%s) | Talla: %s | Stock: %d | Precio final: $%.2f%n",
                nombre, codigo, talla, cantidadStock, calcularPrecioFinal());
    }
}