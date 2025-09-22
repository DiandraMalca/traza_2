package clases;

public class Imagen {
    private int id;
    private String nombreArchivo;

    public Imagen(int id, String nombreArchivo) {
        this.id = id;
        this.nombreArchivo = nombreArchivo;
    }

    public int getId() {
        return id;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    @Override
    public String toString() {
        return "Imagen{" + "id=" + id + ", archivo='" + nombreArchivo + '\'' + '}';
    }
}
