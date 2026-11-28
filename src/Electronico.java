/**
 * Subclase de Producto para artículos electrónicos.
 * Aplica 16% de IVA en el precio final y conserva garantía en meses.
 */
public class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(String codigo, String nombre, double precioBase, int cantidadStock, int garantiaMeses) {
        super(codigo, nombre, precioBase, cantidadStock);
        this.garantiaMeses = garantiaMeses;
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
        System.out.printf("[Electrónico] %s (%s) | Stock: %d | Garantía: %d meses | Precio final: $%.2f%n",
                nombre, codigo, cantidadStock, garantiaMeses, calcularPrecioFinal());
    }
}