package tresde.ui;

import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.SistemaException;
import tresde.modelo.Cliente;
import tresde.modelo.ClienteMayorista;
import tresde.modelo.EstadoPedido;
import tresde.modelo.Pedido;
import tresde.modelo.Producto;
import tresde.servicio.SistemaTresDe;
import tresde.util.ColoresConsola;

import java.sql.SQLException;
import java.util.List;

// Menu de un cliente que ingreso al sistema: hacer pedidos, consultar su estado, ver su
//historial y el catalogo

public class MenuCliente {

    private final SistemaTresDe sistema;
    private final Cliente cliente;

    public MenuCliente(SistemaTresDe sistema, Cliente cliente) {
        this.sistema = sistema;
        this.cliente = cliente;
    }

    public void iniciar() {
        boolean volver = false;
        while (!volver) {
            System.out.println(
                    ColoresConsola.TURQUESA + "\n--- Menu de cliente ---"
                            + ColoresConsola.RESET
            );
            cliente.mostrarMenu();
            int opcion = Consola.leerEntero(
                    ColoresConsola.TURQUESA + "Opcion: " + ColoresConsola.RESET
            );

            if (opcion == 1)
                hacerPedido();
            else if (opcion == 2)
                consultarEstado();
            else if (opcion == 3)
                verHistorial();
            else if (opcion == 4)
                verCatalogo();
            else if (opcion == 5)
                volver = true;
            else
                Consola.mostrarError("Opcion invalida.");

            if (!volver)
                Consola.pausar();
        }
    }

    private void verCatalogo() {
        Consola.mostrarMensaje("\n--- Catalogo ---");
        if (sistema.getProductos().estaVacio()) {
            Consola.mostrarMensaje("Todavia no hay productos cargados.");
            return;
        }
        for (Producto producto : sistema.getProductos()) {
            Consola.mostrarMensaje("Codigo: " + producto.getCodigo() + " | " + producto.getNombre()
                    + " | " + producto.getDescripcion() + " | Precio: $" + String.format("%.2f", producto.getPrecio()));
        }
    }

    private void hacerPedido() {
        verCatalogo();
        if (sistema.getProductos().estaVacio())
            return;

        Consola.mostrarMensaje("Los clientes mayoristas tienen 30% de descuento comprando "
                + ClienteMayorista.CANTIDAD_MINIMA + " o mas unidades.");
        String codigo = Consola.leerCodigoProducto(sistema);
        if (codigo == null)
            return;
        int cantidad = Consola.leerEnteroOCancelar("Cantidad");
        if (cantidad == 0)
            return;

        try {
            // Primero se muestra un resumen para que el cliente confirme, todavia no se guarda nada
            Producto producto = sistema.buscarProducto(codigo);
            double precioUnitario = cliente.calcularPrecioFinal(producto, cantidad);

            Consola.mostrarMensaje("\n===== Resumen de tu pedido =====");
            Consola.mostrarMensaje("Producto: " + producto.getNombre());
            Consola.mostrarMensaje("Cantidad: " + cantidad);
            Consola.mostrarMensaje("Precio unitario: $" + String.format("%.2f", precioUnitario));
            Consola.mostrarMensaje("Total: $" + String.format("%.2f", precioUnitario * cantidad));
            if (producto.hayStock(cantidad))
                Consola.mostrarMensaje("Disponibilidad: lo tenemos listo para retirar.");
            else
                Consola.mostrarMensaje("Disponibilidad: lo fabricamos a pedido, te avisamos cuando este listo.");

            Consola.mostrarMensaje("\n1. Confirmar pedido");
            Consola.mostrarMensaje("2. Cancelar");
            if (Consola.leerEntero("Opcion: ") != 1) {
                Consola.mostrarMensaje("Pedido cancelado, no se registro nada.");
                return;
            }

            Pedido pedido = sistema.realizarPedido(cliente, codigo, cantidad);
            Consola.mostrarMensaje("\n===== Pedido #" + pedido.getIdPedido() + " registrado =====");
            if (pedido.getEstado() == EstadoPedido.FINALIZADO)
                Consola.mostrarMensaje("Estado: " + pedido.getEstado().getTexto() + ". Tu pedido esta listo para retirar.");
            else
                Consola.mostrarMensaje("Estado: " + pedido.getEstado().getTexto() + ". Tu pedido se esta fabricando.");
        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo guardar en la base de datos: " + e.getMessage());
        }
    }

    // Solo se puede consultar un pedido propio
    private void consultarEstado() {
        int id = Consola.leerEnteroOCancelar("Numero de pedido");
        if (id == 0)
            return;

        try {
            Pedido pedido = sistema.buscarPedido(id);
            if (!pedido.getCliente().getDni().equals(cliente.getDni()))
                throw new DatoInvalidoException("No existe un pedido con el numero " + id + ".");
            Consola.mostrarMensaje("Pedido #" + id + ": " + textoParaCliente(pedido.getEstado()));
        } catch (DatoInvalidoException e) {
            Consola.mostrarError(e.getMessage());
        }
    }

    private void verHistorial() {
        List<Pedido> pedidos = sistema.pedidosDeCliente(cliente.getDni());
        Consola.mostrarMensaje("\n--- Tus pedidos ---");
        if (pedidos.isEmpty()) {
            Consola.mostrarMensaje("Todavia no hiciste ningun pedido.");
            return;
        }
        for (Pedido pedido : pedidos) {
            Consola.mostrarMensaje("Pedido #" + pedido.getIdPedido() + " | " + pedido.getFecha()
                    + " | " + pedido.getProducto().getNombre() + " x" + pedido.getCantidad()
                    + " | Total: $" + String.format("%.2f", pedido.getTotal())
                    + " | " + textoParaCliente(pedido.getEstado()));
        }
    }

    private String textoParaCliente(EstadoPedido estado) {
        if (estado == EstadoPedido.PRODUCCION)
            return "En fabricacion";
        else if (estado == EstadoPedido.IMPRESION)
            return "Imprimiendose";
        else if (estado == EstadoPedido.FINALIZADO)
            return "Listo para retirar";
        else
            return "Retirado";
    }
}
