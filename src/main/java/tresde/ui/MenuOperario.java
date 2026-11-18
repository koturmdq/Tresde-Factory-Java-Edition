package tresde.ui;

import tresde.excepciones.SistemaException;
import tresde.modelo.Empleado;
import tresde.modelo.Pedido;
import tresde.servicio.SistemaTresDe;
import tresde.util.ColoresConsola;

import java.sql.SQLException;

// Menu de los empleados de produccion y de calidad, que trabajan igual: ven los pedidos
//que les tocan y los pasan a la etapa siguiente. Lo que cambia entre uno y otro lo resuelve
//el polimorfismo: mostrarMenu() muestra sus opciones y puedeCambiarEstado() dice que
//pedidos le corresponden

public class MenuOperario {

    private final SistemaTresDe sistema;
    private final Empleado empleado;

    public MenuOperario(SistemaTresDe sistema, Empleado empleado) {
        this.sistema = sistema;
        this.empleado = empleado;
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            System.out.println(
                    ColoresConsola.TURQUESA + "\n--- Menu de " + empleado.getPuesto() + " ---"
                            + ColoresConsola.RESET
            );
            empleado.mostrarMenu();
            int opcion = Consola.leerEntero(
                    ColoresConsola.TURQUESA + "Opcion: " + ColoresConsola.RESET
            );

            if (opcion == 1)
                verPedidos();
            else if (opcion == 2)
                avanzarPedido();
            else if (opcion == 3)
                salir = true;
            else
                Consola.mostrarError("Opcion invalida.");

            if (!salir)
                Consola.pausar();
        }
    }

    // Muestra los pedidos que este empleado puede pasar de etapa
    private void verPedidos() {
        Consola.mostrarMensaje("\n--- Pedidos para vos ---");
        boolean hayPedidos = false;
        for (Pedido pedido : sistema.getPedidos()) {
            if (empleado.puedeCambiarEstado(pedido.getEstado())) {
                Consola.mostrarMensaje(pedido.toString());
                hayPedidos = true;
            }
        }
        if (!hayPedidos)
            Consola.mostrarMensaje("No hay pedidos para vos por ahora.");
    }

    private void avanzarPedido() {
        int id = Consola.leerEnteroOCancelar("Numero de pedido");
        if (id == 0)
            return;

        try {
            sistema.cambiarEstadoPedido(id, empleado);
            Pedido pedido = sistema.buscarPedido(id);
            Consola.mostrarMensaje(
                    ColoresConsola.VERDE +
                            "Pedido #" + id + " actualizado, ahora esta en: "
                            + pedido.getEstado().getTexto() +
                            ColoresConsola.RESET
            );
        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo guardar en la base de datos: " + e.getMessage());
        }
    }
}
