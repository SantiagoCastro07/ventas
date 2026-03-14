public class Venta {
    private Cliente cliente;
    private Producto producto;
    private Vendedor vendedor;
    private String fecha;
    private String formaPago;
    private int cantidad;
    
    public Venta(Cliente cliente, Producto producto, Vendedor vendedor, String fecha, String formaPago, int cantidad){
        this.cliente = cliente;
        this.producto = producto;
        this.vendedor = vendedor;
        this.fecha = fecha;
        this.formaPago = formaPago;
        this.cantidad = cantidad;
        
    }

    public String getFecha(){
        return fecha;
    }

    public String getFormaPago(){
        return formaPago;
    }
    
    public double calcularTotal(){
        return producto.getPrecio() * cantidad;
    }

}
