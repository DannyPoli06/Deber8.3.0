public class ProductoAlimenticio extends Producto {

    private String fechaVencimiento;
    private boolean requiereRefrigeracion;

    public ProductoAlimenticio(String codigo, String nombre, double precioBase, int stock,
                               String fechaVencimiento, boolean requiereRefrigeracion) {
        super(codigo, nombre, precioBase, stock);

        if (fechaVencimiento == null || fechaVencimiento.isEmpty()) {
            throw new IllegalArgumentException("La fecha de vencimiento no puede estar vacía.");
        }

        this.fechaVencimiento = fechaVencimiento;
        this.requiereRefrigeracion = requiereRefrigeracion;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public boolean isRequiereRefrigeracion() {
        return requiereRefrigeracion;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase(); // Sin IVA
    }

    @Override
    public String toString() {
        return super.toString() +
                " ProductoAlimenticio{" +
                "fechaVencimiento='" + fechaVencimiento + '\'' +
                ", requiereRefrigeracion=" + requiereRefrigeracion +
                '}';
    }
}

