package herencia;

public class Moto extends Vehiculo {
    public Moto(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    @Override
    public void mover() {
        System.out.println("La moto avanza con rapidez.");
    }
}
