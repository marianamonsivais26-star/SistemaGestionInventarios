/**
 * Interfaz que define el contrato para aplicar descuentos a los productos.
 * Permite que distintas clases implementen su propia lógica de descuento.
 */
public interface Descontable {
    double aplicarDescuento(double porcentaje);
}