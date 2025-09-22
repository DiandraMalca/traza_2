package clases;

public class DetalleArticuloManufacturado {
    private int id;
    private double cantidad;
    private ArticuloInsumo insumo;

    public DetalleArticuloManufacturado(int id, double cantidad, ArticuloInsumo insumo) {
        this.id = id;
        this.cantidad = cantidad;
        this.insumo = insumo;
    }

    public int getId() {
        return id;
    }

    public double getCantidad() {
        return cantidad;
    }

    public ArticuloInsumo getInsumo() {
        return insumo;
    }

    @Override
    public String toString() {
        return "Detalle{" + "id=" + id + ", cantidad=" + cantidad +
                ", insumo=" + insumo.getNombre() + '}';
    }
}
