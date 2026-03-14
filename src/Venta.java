import java.time.LocalDate;

public class Venta {
    private Cliente cliente;
    private Producto producto;
    private Vendedor vendedor;
    private LocalDate fecha; // Modificado para usar un tipo de dato de fecha
    private String formaPago;
    private int cantidad;

    public Venta(Cliente cliente, Producto producto, Vendedor vendedor, LocalDate fecha, String formaPago, int cantidad){
        this.cliente = cliente;
        this.producto = producto;
        this.vendedor = vendedor;
        this.fecha = fecha;
        this.formaPago = formaPago;
        this.cantidad = cantidad;

        // Se descuenta automáticamente el stock disponible del producto al registrar la venta
        this.producto.reducirStock(cantidad);
    }

    public LocalDate getFecha(){
        return fecha;
    }

    public String getFormaPago(){
        return formaPago;
    }

    public double calcularTotal(){
        return producto.getPrecio() * cantidad;
    }

    public Producto getProducto() {
        return producto;
    }
}