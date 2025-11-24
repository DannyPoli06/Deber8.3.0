import java.util.ArrayList;
import java.util.Random;

public class Inventario {

    private ArrayList<Producto> productos;
    private String nombreTienda;

    public Inventario(String nombreTienda) {
        if (nombreTienda == null || nombreTienda.isEmpty()) {
            throw new IllegalArgumentException("El nombre de la tienda no puede estar vacío.");
        }

        this.nombreTienda = nombreTienda;
        this.productos = new ArrayList<>();
    }

    // ----------metodo estatico ----------

    public static String generarCodigo(String categoria) {
        Random random = new Random();
        int numero = random.nextInt(9000) + 1000; // 4 dígitos
        return categoria.toUpperCase() + "-" + numero;
    }

    // ---------- agregar producto ----------

    public void agregarProducto(Producto p) {
        if (p == null) {
            throw new NullPointerException("El producto no puede ser null.");
        }
        productos.add(p);
    }

    // ---------- buscar producto por codigo ----------

    public Producto buscarPorCodigo(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        throw new ProductoNoEncontradoException("Producto no encontrado: " + codigo);
    }

    // ---------- vender producto ----------

    public double venderProducto(String codigo, int cantidad) throws StockInsuficienteException {

        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor que 0.");
        }

        Producto p = buscarPorCodigo(codigo); // si no existe, ya lanza excepción

        if (p.getStock() < cantidad) {
            throw new StockInsuficienteException("Stock insuficiente para vender " + cantidad);
        }

        p.setStock(p.getStock() - cantidad);
        return p.calcularPrecioFinal() * cantidad;
    }

    // ---------- calcular valor total del invetario ----------

    public double calcularValorInventario() {
        if (productos.isEmpty()) {
            throw new IllegalStateException("Inventario vacío.");
        }

        double total = 0;

        for (Producto p : productos) {
            total += p.calcularPrecioFinal() * p.getStock();
        }

        return total;
    }

    // ---------- listar productos bajo stock ----------

    public ArrayList<Producto> listarProductosBajoStock(int minimo) {
        ArrayList<Producto> bajos = new ArrayList<>();

        for (Producto p : productos) {
            if (p.getStock() < minimo) {
                bajos.add(p);
            }
        }

        return bajos;
    }

    // ---------- ordenar por pprecio ----------

    public void ordenarPorPrecio() {
        // BUBBLE SORT
        for (int i = 0; i < productos.size() - 1; i++) {
            for (int j = 0; j < productos.size() - 1 - i; j++) {

                if (productos.get(j).calcularPrecioFinal() >
                        productos.get(j + 1).calcularPrecioFinal()) {

                    Producto temp = productos.get(j);
                    productos.set(j, productos.get(j + 1));
                    productos.set(j + 1, temp);
                }
            }
        }
    }

    // ---------- to string ----------

    @Override
    public String toString() {
        return "Inventario{" +
                "nombreTienda='" + nombreTienda + '\'' +
                ", productos=" + productos +
                '}';
    }
}

