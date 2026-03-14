import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("--- VENTA DE PRODUCTOS ---");

        // 1. Creación de 2 proveedores
        Proveedor proveedor_temu = new Proveedor(1, "Temu", "Tienda de productos Chinos", "China");
        Proveedor proveedor_nacional = new Proveedor(2, "ElectroCol", "Electrónicos Nacionales", "Colombia");

        // 2. Creación de 5 productos
        Producto prod_tv = new Producto(1, "TV LG", "Televisor de 50P", 500, 10, proveedor_temu);
        Producto prod_nevera = new Producto(2, "Nevera Haceb", "19 Libras", 230, 5, proveedor_nacional);
        Producto prod_radio = new Producto(3, "Radio Sony", "Radio con Bluetooth", 50, 20, proveedor_temu);
        Producto prod_celular = new Producto(4, "Samsung Galaxy", "Celular S22", 800, 15, proveedor_nacional);
        Producto prod_audifonos = new Producto(5, "Audífonos Bose", "Cancelación de ruido", 150, 30, proveedor_temu);

        // 3. Creación de 5 clientes
        Cliente cli_1 = new Cliente(1, "109166374", "CC", "Carlos Andres", "Martinez", "31099283847", "carlos@gmail.com");
        Cliente cli_2 = new Cliente(2, "109188938", "Pasaporte", "Mario", "Cardenas", "322988495", "mario@gmail.com");
        Cliente cli_3 = new Cliente(3, "123456789", "CC", "Ana Maria", "Gomez", "3001234567", "ana@gmail.com");
        Cliente cli_4 = new Cliente(4, "987654321", "CE", "Luis", "Perez", "3119876543", "luis@gmail.com");
        Cliente cli_5 = new Cliente(5, "112233445", "CC", "Laura", "Sanchez", "3201122334", "laura@gmail.com");

        // 4. Creación de 2 vendedores
        Vendedor vend_1 = new Vendedor(1, "100200300", "CC", "Juan", "Perez", "3100000000", "juan@ventas.com", "Auxiliar", "V001");
        Vendedor vend_2 = new Vendedor(2, "400500600", "CC", "Diana", "Lopez", "3200000000", "diana@ventas.com", "Asesor", "V002");

        // Lista para guardar las ventas
        List<Venta> listaVentas = new ArrayList<>();

        // 5. Creación de 5 ventas en diferentes meses
        System.out.println("\nRegistrando ventas y descontando stock...");

        // Venta en Febrero (Mes 2) - Entra en el rango de Enero a Junio
        listaVentas.add(new Venta(cli_1, prod_tv, vend_1, LocalDate.of(2026, Month.FEBRUARY, 10), "Efectivo", 2));

        // Venta en Mayo (Mes 5) - Entra en el rango de Enero a Junio
        listaVentas.add(new Venta(cli_2, prod_nevera, vend_2, LocalDate.of(2026, Month.MAY, 22), "Tarjeta", 1));

        // Venta en Septiembre (Mes 9) - Fuera del rango
        listaVentas.add(new Venta(cli_3, prod_celular, vend_1, LocalDate.of(2026, Month.SEPTEMBER, 5), "Efectivo", 3));

        // Venta en Abril (Mes 4) - Entra en el rango de Enero a Junio
        listaVentas.add(new Venta(cli_4, prod_audifonos, vend_2, LocalDate.of(2026, Month.APRIL, 15), "Transferencia", 5));

        // Venta en Noviembre (Mes 11) - Fuera del rango
        listaVentas.add(new Venta(cli_5, prod_radio, vend_1, LocalDate.of(2026, Month.NOVEMBER, 20), "Tarjeta", 2));

        // Comprobación de que el stock fue descontado
        System.out.println("Stock restante del TV LG (Inició en 10, se vendieron 2): " + prod_tv.getStock());
        System.out.println("Stock restante de Audífonos (Inició en 30, se vendieron 5): " + prod_audifonos.getStock());

        // Llamado al método de consulta por periodo
        consultarVentasPrimerSemestre(listaVentas);
    }

    // Método que permite visualizar las ventas realizadas desde enero hasta junio
    public static void consultarVentasPrimerSemestre(List<Venta> ventas) {
        System.out.println("\n--- VENTAS REGISTRADAS ENTRE ENERO Y JUNIO ---");
        boolean hayVentas = false;

        for (Venta v : ventas) {
            int mesVenta = v.getFecha().getMonthValue();

            // Condición: Meses del 1 (Enero) al 6 (Junio)
            if (mesVenta >= 1 && mesVenta <= 6) {
                System.out.println("Fecha: " + v.getFecha() +
                        " | Producto: " + v.getProducto().getNombre() +
                        " | Total: $" + v.calcularTotal() +
                        " | Pago: " + v.getFormaPago());
                hayVentas = true;
            }
        }

        if (!hayVentas) {
            System.out.println("No se encontraron ventas en este periodo.");
        }
    }
}