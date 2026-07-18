package factura;

public class Principal {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Carlos Perez", "3001234567");

        Producto[] productos = {
            new Producto(101, "Cuaderno", 2, 4500),
            new Producto(102, "Lapicero", 3, 1200),
            new Producto(103, "Carpeta", 1, 3000)
        };

        Factura factura = new Factura(1, "2025-03-26", cliente, productos);
        factura.imprimir();
    }
}
