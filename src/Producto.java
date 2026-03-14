public class Producto {

    private int id;
    private String nombre;
    private String descripcion;
    private double precio;
    private int stock;
    private Proveedor proveedor;

    public Producto(int id, String nombre, String descripcion, double precio, int stock, Proveedor proveedor) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
        this.proveedor = proveedor;
    }

    public String getNombre(){
        return nombre;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public double getPrecio(){
        return precio;
    }

    public int getStock(){
        return stock;
    }

    // NUEVO MÉTODO: Permite reducir el stock tras una venta
    public void reducirStock(int cantidadVendida) {
        if (this.stock >= cantidadVendida) {
            this.stock -= cantidadVendida;
        } else {
            System.out.println("Alerta: Stock insuficiente para " + this.nombre);
        }
    }
}