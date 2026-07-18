package herencia;

public class Principal {
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", 180, 4);
        Moto moto = new Moto("Yamaha", 160);
        Avion avion = new Avion("Airbus", 900);

        carro.mostrarInformacion();
        carro.mostrarPuertas();
        carro.mover();

        moto.mostrarInformacion();
        moto.mover();

        avion.mostrarInformacion();
        avion.mover();
    }
}
