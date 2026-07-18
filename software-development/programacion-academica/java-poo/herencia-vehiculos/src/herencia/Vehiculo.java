package herencia;

public class Vehiculo {
    protected String marca;
    protected int velocidadMaxima;

    public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + marca + " | Velocidad maxima: " + velocidadMaxima + " km/h");
    }

    public void mover() {
        System.out.println("El vehiculo se esta moviendo.");
    }
}
