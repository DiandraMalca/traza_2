
import java.util.HashSet;
import clases.*;

public class Main {
    public static void main(String[] args) {
        // Crear categorías
        Categoria catPizzas = new Categoria(1, "Pizzas");
        Categoria catLomos = new Categoria(2, "Lomos");
        Categoria catSandwich = new Categoria(3, "Sandwich");
        Categoria catInsumos = new Categoria(4, "Insumos");

        System.out.println("=== Categorías ===");
        System.out.println(catPizzas);
        System.out.println(catLomos);
        System.out.println(catSandwich);
        System.out.println(catInsumos);

        // Crear unidades de medida
        UnidadDeMedida kg = new UnidadDeMedida(1, "Kilogramos");
        UnidadDeMedida gr = new UnidadDeMedida(2, "Gramos");
        UnidadDeMedida lt = new UnidadDeMedida(3, "Litros");

        // Crear insumos
        ArticuloInsumo sal = new ArticuloInsumo(1, "Sal", catInsumos, gr, true);
        ArticuloInsumo aceite = new ArticuloInsumo(2, "Aceite", catInsumos, lt, true);
        ArticuloInsumo carne = new ArticuloInsumo(3, "Carne", catInsumos, kg, true);
        ArticuloInsumo harina = new ArticuloInsumo(4, "Harina", catInsumos, kg, true);

        System.out.println("\n=== Insumos ===");
        System.out.println(sal);
        System.out.println(aceite);
        System.out.println(carne);
        System.out.println(harina);

        // Crear imágenes
        Imagen img1 = new Imagen(1, "imagen1_pizzaHawaina1.png");
        Imagen img2 = new Imagen(2, "imagen2_pizzaHawaina2.png");
        Imagen img3 = new Imagen(3, "imagen3_pizzaHawaina3.png");
        Imagen img4 = new Imagen(4, "imagen4_lomoCompleto1.png");
        Imagen img5 = new Imagen(5, "imagen5_lomoCompleto2.png");
        Imagen img6 = new Imagen(6, "imagen6_lomoCompleto3.png");

        // Crear detalles de manufacturados
        DetalleArticuloManufacturado detallePizza1 = new DetalleArticuloManufacturado(1, 1, sal);
        DetalleArticuloManufacturado detallePizza2 = new DetalleArticuloManufacturado(2, 2, harina);
        DetalleArticuloManufacturado detallePizza3 = new DetalleArticuloManufacturado(3, 1, aceite);

        DetalleArticuloManufacturado detalleLomo1 = new DetalleArticuloManufacturado(4, 1, sal);
        DetalleArticuloManufacturado detalleLomo2 = new DetalleArticuloManufacturado(5, 1, aceite);
        DetalleArticuloManufacturado detalleLomo3 = new DetalleArticuloManufacturado(6, 1, carne);

        // Crear manufacturados
        ArticuloManufacturado pizzaHawaina = new ArticuloManufacturado(1, "Pizza Hawaiana", catPizzas);
        pizzaHawaina.agregarImagen(img1);
        pizzaHawaina.agregarImagen(img2);
        pizzaHawaina.agregarImagen(img3);
        pizzaHawaina.agregarDetalle(detallePizza1);
        pizzaHawaina.agregarDetalle(detallePizza2);
        pizzaHawaina.agregarDetalle(detallePizza3);

        ArticuloManufacturado lomoCompleto = new ArticuloManufacturado(2, "Lomo Completo", catLomos);
        lomoCompleto.agregarImagen(img4);
        lomoCompleto.agregarImagen(img5);
        lomoCompleto.agregarImagen(img6);
        lomoCompleto.agregarDetalle(detalleLomo1);
        lomoCompleto.agregarDetalle(detalleLomo2);
        lomoCompleto.agregarDetalle(detalleLomo3);

        // Usar el gestor
        GestorArticulos gestor = new GestorArticulos();
        gestor.agregarManufacturado(pizzaHawaina);
        gestor.agregarManufacturado(lomoCompleto);

        System.out.println("\n=== Artículos Manufacturados ===");
        for (ArticuloManufacturado a : gestor.getTodos()) {
            System.out.println(a);
        }

        // Buscar por ID
        System.out.println("\n=== Buscar por ID (2) ===");
        System.out.println(gestor.buscarPorId(2));

        // Actualizar un manufacturado
        ArticuloManufacturado pizzaHawainaEditada = new ArticuloManufacturado(1, "Pizza Hawaiana EDITADA", catPizzas);
        pizzaHawainaEditada.agregarImagen(img1);
        pizzaHawainaEditada.agregarDetalle(detallePizza1);
        gestor.actualizar(pizzaHawainaEditada);

        System.out.println("\n=== Después de actualizar ===");
        for (ArticuloManufacturado a : gestor.getTodos()) {
            System.out.println(a);
        }

        // Eliminar un manufacturado
        gestor.eliminarPorId(2);

        System.out.println("\n=== Después de eliminar ID 2 ===");
        for (ArticuloManufacturado a : gestor.getTodos()) {
            System.out.println(a);
        }
    }
}
