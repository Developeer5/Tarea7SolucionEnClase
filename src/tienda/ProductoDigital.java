package tienda;

public class ProductoDigital extends Producto implements DescuentoAplicable{


    double costoLicencia;

    public ProductoDigital(String nombre, double precioBase, double costoLicencia) {
        super(nombre, precioBase);
        this.costoLicencia = costoLicencia;
    }

    @Override
    public double calcularPrecioFinal() {
        //calcular PRecioFinal = precioBase + costoLicencia

        return this.precioBase + this.costoLicencia;
    }
    @Override
    public double aplicarDescuento(double porcentaje) {
        double nuevoValor = this.precioBase * porcentaje/100;
        setPrecioBase(this.precioBase - nuevoValor);
        return calcularPrecioFinal();
    }

    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        System.out.printf("Tipo: Digital | Costo Licencia: %.2f | Precio Final: %.2f\n" +
                this.costoLicencia, calcularPrecioFinal());
    }
}
