package receta;

public class Ingrediente {
    private String nombre;
    private int cantidad;
    private double costo;

    public Ingrediente(String nombre, int cantidad, double costo) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.costo = costo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getCosto() {
        return costo;
    }

    public double calcularCosto() {
        return cantidad * costo;
    }
}
