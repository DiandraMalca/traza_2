package clases;

public abstract class Articulo {
    protected int id;
    protected String nombre;
    protected Categoria categoria;

    public Articulo(int id, String nombre, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return "Articulo{" + "id=" + id + ", nombre='" + nombre + '\'' +
                ", categoria=" + categoria.getNombre() + '}';
    }
}
