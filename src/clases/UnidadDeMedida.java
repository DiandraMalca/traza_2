package clases;

public class UnidadDeMedida {
    private int id;
    private String nombre;

    public UnidadDeMedida(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "UnidadDeMedida{" + "id=" + id + ", nombre='" + nombre + '\'' + '}';
    }
}
