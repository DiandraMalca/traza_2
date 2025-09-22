package clases;

import java.util.HashSet;

public class GestorArticulos {
    private HashSet<ArticuloManufacturado> manufacturados;

    public GestorArticulos() {
        this.manufacturados = new HashSet<>();
    }

    public void agregarManufacturado(ArticuloManufacturado art) {
        manufacturados.add(art);
    }

    public ArticuloManufacturado buscarPorId(int id) {
        for (ArticuloManufacturado a : manufacturados) {
            if (a.getId() == id)
                return a;
        }
        return null;
    }

    public boolean eliminarPorId(int id) {
        ArticuloManufacturado art = buscarPorId(id);
        if (art != null) {
            manufacturados.remove(art);
            return true;
        }
        return false;
    }

    public boolean actualizar(ArticuloManufacturado nuevo) {
        ArticuloManufacturado existente = buscarPorId(nuevo.getId());
        if (existente != null) {
            manufacturados.remove(existente);
            manufacturados.add(nuevo);
            return true;
        }
        return false;
    }

    public HashSet<ArticuloManufacturado> getTodos() {
        return manufacturados;
    }
}
