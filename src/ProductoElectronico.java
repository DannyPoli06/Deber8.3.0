public class ProductoElectronico extends Producto {

    private String marca;
    private int garantiaMeses;

    public ProductoElectronico(String codigo, String nombre, double precioBase, int stock,
                               String marca, int garantiaMeses) {
        super(codigo, nombre, precioBase, stock);

        if (marca == null || marca.isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }

        if (garantiaMeses <= 0) {
            throw new IllegalArgumentException("La garantía debe ser mayor que 0.");
        }

        this.marca = marca;
        this.garantiaMeses = garantiaMeses;
    }

    public String getMarca() {
        return marca;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() * 1.12; // IVA 12%
    }


    public boolean aplicarGarantia() {
        return this.garantiaMeses == 12;
    }


    public double aplicarGarantia(int mesesExtras) {
        if (mesesExtras <= 0) {
            throw new IllegalArgumentException("Los meses extra deben ser mayores a 0.");
        }
        return mesesExtras * (getPrecioBase() * 0.05);
    }

    @Override
    public String toString() {
        return super.toString() +
                " ProductoElectronico{" +
                "marca='" + marca + '\'' +
                ", garantiaMeses=" + garantiaMeses +
                '}';
    }
}

