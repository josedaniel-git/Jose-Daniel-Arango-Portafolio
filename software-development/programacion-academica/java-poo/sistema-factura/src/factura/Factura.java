package factura;

public class Factura {
    private int consecutivo;
    private String fecha;
    private Cliente cliente;
    private Producto[] productos;

    public Factura(int consecutivo, String fecha, Cliente cliente, Producto[] productos) {
        this.consecutivo = consecutivo;
        this.fecha = fecha;
        this.cliente = cliente;
        this.productos = productos;
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (Producto producto : productos) {
            subtotal += producto.calcularTotal();
        }
        return subtotal;
    }

    public double calcularIva() {
        return calcularSubtotal() * 0.19;
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularIva();
    }

    public void imprimir() {
        System.out.println("Factura No. " + consecutivo + " - " + fecha);
        System.out.println("Cliente: " + cliente.getNombre() + " | Telefono: " + cliente.getTelefono());
        System.out.println("Productos:");

        for (Producto producto : productos) {
            System.out.println(producto.getCodigo() + " - " + producto.getNombre() + " x" + producto.getCantidad() + " = " + producto.calcularTotal());
        }

        System.out.println("Subtotal: " + calcularSubtotal());
        System.out.println("IVA: " + calcularIva());
        System.out.println("Total: " + calcularTotal());
    }
}
