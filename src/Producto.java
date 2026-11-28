/**
 * Clase abstracta base que agrupa atributos y comportamientos comunes
 * de todos los productos del inventario. No puede instanciarse directamente.
 */
public abstract class Producto implements Descontable {
    protected String codigo;
    protected String nombre;
    protected double precioBase;
    protected int cantidadStock;

    public Producto(String codigo, String nombre, double precioBase, int cantidadStock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.cantidadStock = cantidadStock;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getCantidadStock() {
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock) {
        this.cantidadStock = cantidadStock;
    }

    // Métodos abstractos: obligan a cada subclase a definir su propio comportamiento
    public abstract double calcularPrecioFinal();
    public abstract void mostrarDetalles();
}