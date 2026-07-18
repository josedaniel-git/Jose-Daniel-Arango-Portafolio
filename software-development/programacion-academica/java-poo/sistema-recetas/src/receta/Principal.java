package receta;

public class Principal {
    public static void main(String[] args) {
        Chef chef = new Chef("Carlos", "Comida casera");

        Ingrediente[] ingredientes = {
            new Ingrediente("Arroz", 2, 2500),
            new Ingrediente("Pollo", 1, 12000),
            new Ingrediente("Verduras", 3, 1800)
        };

        Receta receta = new Receta("Almuerzo sencillo", chef, ingredientes);
        receta.mostrar();
    }
}
