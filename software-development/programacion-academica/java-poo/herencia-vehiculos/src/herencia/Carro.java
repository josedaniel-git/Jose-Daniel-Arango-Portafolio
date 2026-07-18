package herencia;

public class Carro extends Vehiculo {
    private int puertas;

    public Carro(String marca, int velocidadMaxima, int puertas) {
        super(marca, velocidadMaxima);
        this.puertas = puertas;
    }

    @Override
    public void mover() {
        System.out.println("El carro avanza por carretera.");
    }

    public void mostrarPuertas() {
        System.out.println("Puertas: " + puertas);
    }
}
