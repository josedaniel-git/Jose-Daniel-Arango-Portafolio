package herencia;

public class Avion extends Vehiculo {
    public Avion(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    @Override
    public void mover() {
        System.out.println("El avion despega y vuela.");
    }
}
