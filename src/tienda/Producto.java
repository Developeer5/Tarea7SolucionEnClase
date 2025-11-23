package tienda;

public abstract class Producto {
    String nombre;
    double precioBase;

    public Producto(String nombre, double precioBase) {
        this.nombre = nombre;
        this.precioBase = precioBase;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public abstract double calcularPrecioFinal();
    public void mostrarInformacion(){
        System.out.printf("Producto: %s, Precio base %.2f", this.nombre, this.precioBase);
    }

}
