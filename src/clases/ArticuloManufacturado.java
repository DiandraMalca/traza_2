package clases;

import java.util.HashSet;

public class ArticuloManufacturado extends Articulo {
    private HashSet<Imagen> imagenes;
    private HashSet<DetalleArticuloManufacturado> detalles;

    public ArticuloManufacturado(int id, String nombre, Categoria categoria) {
        super(id, nombre, categoria);
        this.imagenes = new HashSet<>();
        this.detalles = new HashSet<>();
    }

    public void agregarImagen(Imagen img) {
        imagenes.add(img);
    }

    public void agregarDetalle(DetalleArticuloManufacturado detalle) {
        detalles.add(detalle);
    }

    public HashSet<Imagen> getImagenes() {
        return imagenes;
    }

    public HashSet<DetalleArticuloManufacturado> getDetalles() {
        return detalles;
    }

    @Override
    public String toString() {
        return "ArticuloManufacturado{" + "id=" + id + ", nombre='" + nombre + '\'' +
                ", categoria=" + categoria.getNombre() +
                ", imagenes=" + imagenes.size() +
                ", detalles=" + detalles.size() + '}';
    }
}
