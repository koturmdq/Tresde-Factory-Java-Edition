package tresde.modelo;

import tresde.excepciones.CambioEstadoInvalidoException;
import tresde.excepciones.DatoInvalidoException;
import java.time.LocalDate;

//Pedido de un cliente por un producto
 // si alcanza el stock pasa a FINALIZADO, listo para retirar y el servicio debe descontar el stock
 // si no alcanza se fabrica

public class Pedido {

    private int idPedido;
    private final LocalDate fecha;
    private final Cliente cliente;
    private final Producto producto;
    private final int cantidad;
    private final double precioUnitario;
    private final double total;
    private EstadoPedido estado;


    public Pedido(Cliente cliente, Producto producto, int cantidad) throws DatoInvalidoException {
        if (cliente == null || producto == null)
            throw new DatoInvalidoException("El pedido necesita un cliente y un producto.");
        if (cantidad < 1)
            throw new DatoInvalidoException("La cantidad debe ser al menos 1.");

        this.idPedido = 0;
        this.fecha = LocalDate.now();
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = cliente.calcularPrecioFinal(producto, cantidad); // polimorfismo
        this.total = precioUnitario * cantidad;
        this.estado = determinarEstadoInicial(producto, cantidad);
    }


    public Pedido(int idPedido, LocalDate fecha, Cliente cliente, Producto producto,
                  int cantidad, double precioUnitario, double total, EstadoPedido estado) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.total = total;
        this.estado = estado;
    }

    private static EstadoPedido determinarEstadoInicial(Producto producto, int cantidad) {
        if (producto.hayStock(cantidad))
            return EstadoPedido.FINALIZADO;
        return EstadoPedido.PRODUCCION;
    }

    public void avanzarEstado(Empleado empleado) throws CambioEstadoInvalidoException {
        if (!empleado.puedeCambiarEstado(estado))
            throw new CambioEstadoInvalidoException(
                    empleado.getRol() + " no puede cambiar un pedido en estado " + estado.getTexto() + ".");
        estado = estado.siguiente();
    }

    public boolean estaActivo() {
        return estado != EstadoPedido.RETIRADO;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double getTotal() {
        return total;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    @Override
    public String toString() {
        return "Pedido #" + idPedido + " | Fecha: " + fecha + " | Cliente: " + cliente.getDni()
                + " | Producto: " + producto.getCodigo() + " | Cantidad: " + cantidad
                + " | Total: $" + String.format("%.2f", total) + " | Estado: " + estado.getTexto();
    }

}