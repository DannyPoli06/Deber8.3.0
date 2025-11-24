public class ProductoRopa extends Producto {

    private String talla;
    private String material;

    public ProductoRopa(String codigo, String nombre, double precioBase, int stock,
                        String talla, String material) {
        super(codigo, nombre, precioBase, stock);

        if (talla == null || talla.isEmpty()) {
            throw new IllegalArgumentException("La talla no puede estar vacía.");
        }

        if (material == null || material.isEmpty()) {
            throw new IllegalArgumentException("El material no puede estar vacío.");
        }

        this.talla = talla;
        this.material = material;
    }

    public String getTalla() {
        return talla;
    }

    public String getMaterial() {
        return material;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12; // IVA 12%
    }

    @Override
    public String toString() {
        return super.toString() +
                " ProductoRopa{" +
                "talla='" + talla + '\'' +
                ", material='" + material + '\'' +
                '}';
    }
}

