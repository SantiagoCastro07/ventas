public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("Venta de Productos!");

        Proveedor proveedor_temu = new Proveedor(
            1, 
            "Temu", 
            "Tienda de productos Chinos", 
            "China");

        Producto producto_tv = new Producto(
            1, 
            "TV LG", 
            "Televisor de 50P", 
            500, 
            10,
            proveedor_temu);

        Producto producto_nevera = new Producto(
            2, 
            "Nevera Haceb", 
            "Nevera Haceb de 19 Libras", 
            230, 
            5,
            proveedor_temu);

        Cliente cliente_1 = new Cliente(
            1, 
            "109166374", 
            "Cedula", 
            "Carlos Andres", 
            "Martinez", 
            "31099283847", 
            "carlosandres@gmail.com");

        Cliente cliente_2 = new Cliente(
            2, 
            "109188938", 
            "Pasaporte", 
            "Mario", 
            "Cardenas Torrado", 
            "322988495", 
            "cardenast@gmail.com");

        Vendedor vendedor_1 = new Vendedor(
            1,
            "109166374",
            "Cedula",
            "Juan",
            "Perez",
            "31099283847",
            "juanperez@gmail.com",
            "Auxiliar",
            "V001"
        );

        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("VENDEDOR");
        System.out.println(vendedor_1.getVendedorCompleto());
        System.out.println("++++++++++++++++++++++++++++++++++++++++++++++++");
        
        Venta venta_1 = new Venta(cliente_1, producto_tv, vendedor_1, "07/03/2026", "Efectivo", 2);

        System.out.println(cliente_1.getNombre());
        System.out.println(producto_tv.getNombre()+ " - " +producto_tv.getDescripcion());
        System.out.println(venta_1.getFecha());
        System.out.println(venta_1.getFormaPago());
        System.out.println(venta_1.calcularTotal());

        System.out.println(producto_tv.getStock());


    }
}
