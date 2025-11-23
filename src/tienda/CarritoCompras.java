package tienda;
import java.util.List;
import java.util.ArrayList;

public class CarritoCompras {
    List<Producto> productos;

    public CarritoCompras() {
        this.productos = new ArrayList<>();
    }

    public void agregarProducto(Producto p){
        //Agrego el producto a la lista de productos
        productos.add(p);

    }

    public void vaciarCarrito(){
        //Dejar la lista de productos vacía
        productos.clear();
    }

    public void mostrarProductos(){
        //Verifica si la lista de productos esta vacia
        if(productos.isEmpty()){
            System.out.println("El carrito está vacío. Por facor agrega productos");
        }
        else {
            System.out.println("Listado de productos");
            for (Producto p : productos){
                p.mostrarInformacion();
            }
        }

    }
    public double calcularTotal(){
        //Calcular la sumatoria de todos los productos del carrito
        double total=0;
        if(!productos.isEmpty()){
            for (producto p:productos) {
                total += p.calcularPrecioFinal();
            }
        }
        return total;

    }


}
