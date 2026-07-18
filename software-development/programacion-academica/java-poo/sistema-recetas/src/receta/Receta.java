package receta;

public class Receta {
    private String nombre;
    private Chef chef;
    private Ingrediente[] ingredientes;

    public Receta(String nombre, Chef chef, Ingrediente[] ingredientes) {
        this.nombre = nombre;
        this.chef = chef;
        this.ingredientes = ingredientes;
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (Ingrediente ingrediente : ingredientes) {
            subtotal += ingrediente.calcularCosto();
        }
        return subtotal;
    }

    public double calcularIva() {
        return calcularSubtotal() * 0.19;
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularIva();
    }

    public void mostrar() {
        System.out.println("Receta: " + nombre);
        System.out.println("Chef: " + chef.getNombre() + " | Especialidad: " + chef.getEspecialidad());
        System.out.println("Ingredientes:");

        for (Ingrediente ingrediente : ingredientes) {
            System.out.println("- " + ingrediente.getNombre() + " x" + ingrediente.getCantidad() + " = " + ingrediente.calcularCosto());
        }

        System.out.println("Subtotal: " + calcularSubtotal());
        System.out.println("IVA: " + calcularIva());
        System.out.println("Total: " + calcularTotal());
    }
}
