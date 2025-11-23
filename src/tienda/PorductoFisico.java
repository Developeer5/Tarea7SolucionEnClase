package tienda;

public class PorductoFisico extends Producto implements DescuentoAplicable{


    //atributos
    double costoEnvio;
    double impuestoIVA; //porcentaje impuesto

    public PorductoFisico(String nombre, double precioBase, double costoEnvio, double impuestoIVA) {
        super(nombre, precioBase);
        this.costoEnvio = costoEnvio;
        this.impuestoIVA = impuestoIVA;
    }



    @Override
    public double calcularPrecioFinal() {
        double valorIVA = this.precioBase * this.impuestoIVA/100;
        return (this.precioBase + valorIVA + this.costoEnvio);
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        //AplicarDescuento: Modificar el precioBase y retornar el precio con descuento
        double nuevoValor = this.precioBase * porcentaje/100;
        setPrecioBase(this.precioBase - nuevoValor);

        return calcularPrecioFinal();
    }
    @Override
    public void mostrarInformacion(){
        super.mostrarInformacion();
        //Tipo producto(fisico) | costo de envio | IVA | Precio final (informacion a mostrar)
        System.out.printf("Tipo: Fisico | Costo envio: %.2f | Precio Fina: %.2f", this.costoEnvio,this.precioBase*impuestoIVA/100, calcularPrecioFinal());

    }
}
