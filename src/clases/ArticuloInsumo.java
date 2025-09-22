package clases;

public class ArticuloInsumo extends Articulo {
    private UnidadDeMedida unidadDeMedida;
    private boolean esParaElaborar;

    public ArticuloInsumo(int id, String nombre, Categoria categoria, UnidadDeMedida unidad, boolean esParaElaborar) {
        super(id, nombre, categoria);
        this.unidadDeMedida = unidad;
        this.esParaElaborar = esParaElaborar;
    }

    public UnidadDeMedida getUnidadDeMedida() {
        return unidadDeMedida;
    }

    public boolean isEsParaElaborar() {
        return esParaElaborar;
    }

    @Override
    public String toString() {
        return "ArticuloInsumo{" + "id=" + id + ", nombre='" + nombre + '\'' +
                ", unidad=" + unidadDeMedida.getNombre() +
                ", esParaElaborar=" + esParaElaborar + '}';
    }
}
