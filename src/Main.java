//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("===== PRUEBAS DE EXCEPCIONES DE CREACIÓN =====");

        // 1. Producto con precio negativo → PrecioInvalidoException
        try {
            Producto p1 = new ProductoAlimenticio("ALIM-0001", "Leche", -50, 10, "2025-01-01", true);
        } catch (PrecioInvalidoException e) {
            System.out.println("OK PrecioInvalidoException: " + e.getMessage());
        }

        // 2. Producto con código vacío → IllegalArgumentException
        try {
            Producto p2 = new ProductoRopa("", "Camisa", 50, 10, "L", "Algodón");
        } catch (IllegalArgumentException e) {
            System.out.println("OK IllegalArgumentException: " + e.getMessage());
        }

        System.out.println("\n===== CREANDO INVENTARIO =====");
        Inventario inventario = new Inventario("SuperTienda");

        System.out.println("\n===== AGREGANDO 10 PRODUCTOS VÁLIDOS =====");

        // Electrónicos
        Producto e1 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Celular", 500, 10, "Samsung", 12);
        Producto e2 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Laptop", 1200, 3, "Dell", 24);

        // Alimenticios
        Producto a1 = new ProductoAlimenticio(Inventario.generarCodigo("ALIM"), "Leche", 1.5, 50, "2025-03-01", true);
        Producto a2 = new ProductoAlimenticio(Inventario.generarCodigo("ALIM"), "Pan", 0.80, 30, "2024-12-10", false);

        // Ropa
        Producto r1 = new ProductoRopa(Inventario.generarCodigo("ROPA"), "Camiseta", 15, 20, "M", "Algodón");
        Producto r2 = new ProductoRopa(Inventario.generarCodigo("ROPA"), "Pantalón", 30, 12, "L", "Jean");

        // Más productos para completar 10
        Producto e3 = new ProductoElectronico(Inventario.generarCodigo("ELEC"), "Tablet", 300, 5, "Lenovo", 12);
        Producto a3 = new ProductoAlimenticio(Inventario.generarCodigo("ALIM"), "Queso", 4, 8, "2025-02-02", true);
        Producto r3 = new ProductoRopa(Inventario.generarCodigo("ROPA"), "Zapatillas", 55, 7, "42", "Cuero");
        Producto r4 = new ProductoRopa(Inventario.generarCodigo("ROPA"), "Gorro", 10, 25, "Única", "Lana");

        // Agregar
        inventario.agregarProducto(e1);
        inventario.agregarProducto(e2);
        inventario.agregarProducto(a1);
        inventario.agregarProducto(a2);
        inventario.agregarProducto(r1);
        inventario.agregarProducto(r2);
        inventario.agregarProducto(e3);
        inventario.agregarProducto(a3);
        inventario.agregarProducto(r3);
        inventario.agregarProducto(r4);

        System.out.println("Productos agregados correctamente.");

        System.out.println("\n===== VENTAS =====");

        try {
            double venta1 = inventario.venderProducto(a1.getCodigo(), 5);
            System.out.println("Venta exitosa, total: $" + venta1);
        } catch (Exception e) {
            System.out.println("Error en venta 1: " + e.getMessage());
        }

        // Venta con cantidad negativa → IllegalArgumentException
        try {
            inventario.venderProducto(r1.getCodigo(), -3);
        } catch (Exception e) {
            System.out.println("OK venta cantidad negativa: " + e.getMessage());
        }

        // Venta con stock insuficiente → StockInsuficienteException
        try {
            inventario.venderProducto(e2.getCodigo(), 100);
        } catch (Exception e) {
            System.out.println("OK StockInsuficienteException: " + e.getMessage());
        }

        // Búsqueda de producto inexistente
        try {
            inventario.buscarPorCodigo("NO-EXISTE");
        } catch (ProductoNoEncontradoException e) {
            System.out.println("OK ProductoNoEncontradoException: " + e.getMessage());
        }

        System.out.println("\n===== VALOR TOTAL DEL INVENTARIO =====");
        System.out.println("Valor total: $" + inventario.calcularValorInventario());

        System.out.println("\n===== PRODUCTOS BAJO STOCK (<5) =====");
        for (Producto p : inventario.listarProductosBajoStock(5)) {
            System.out.println(p);
        }

        System.out.println("\n===== ORDENANDO POR PRECIO =====");
        inventario.ordenarPorPrecio();
        System.out.println(inventario);

        System.out.println("\n===== FIN DEL PROGRAMA =====");
    }
}
