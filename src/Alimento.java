/**
 * Subclase de Producto para alimentos.
 * Incluye fecha de caducidad y tope de descuento del 25%.
 */
public class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String codigo, String nombre, double precioBase, int cantidadStock, String fechaCaducidad) {
        super(codigo, nombre, precioBase, cantidadStock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public double calcularPrecioFinal() {
        return precioBase;
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        double descuentoAplicado = Math.min(porcentaje, 25.0);
        return calcularPrecioFinal() * (1 - (descuentoAplicado / 100.0));
    }

    @Override
    public void mostrarDetalles() {
        System.out.printf("[Alimento] %s (%s) | Stock: %d | Caducidad: %s | Precio final: $%.2f%n",
                nombre, codigo, cantidadStock, fechaCaducidad, calcularPrecioFinal());
    }
}