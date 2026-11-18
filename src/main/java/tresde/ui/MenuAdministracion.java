package tresde.ui;

import tresde.excepciones.SistemaException;
import tresde.modelo.Cliente;
import tresde.modelo.Empleado;
import tresde.modelo.EmpleadoAdministracion;
import tresde.modelo.EmpleadoCalidad;
import tresde.modelo.EmpleadoProduccion;
import tresde.modelo.Pedido;
import tresde.modelo.Producto;
import tresde.servicio.SistemaTresDe;
import tresde.util.ColoresConsola;

import java.sql.SQLException;

// Menu de los empleados de administracion, controlan los pedidos finalizados, el catalogo y el stock, los clientes y los empleados

public class MenuAdministracion {

    private final SistemaTresDe sistema;
    private final Empleado empleado;

    public MenuAdministracion(SistemaTresDe sistema, Empleado empleado) {
        this.sistema = sistema;
        this.empleado = empleado;
    }

    public void iniciar() {
        boolean salir = false;
        while (!salir) {
            Consola.mostrarMensaje(
                    "\n" + ColoresConsola.TURQUESA +
                            "========== MENU DE ADMINISTRACION ==========" +
                            ColoresConsola.RESET
            );

            empleado.mostrarMenu();

            Consola.mostrarMensaje(
                    ColoresConsola.TURQUESA +
                            "=============================================" +
                            ColoresConsola.RESET
            );

            int opcion = Consola.leerEntero(
                    ColoresConsola.TURQUESA + "Opcion: " + ColoresConsola.RESET
            );

            if (opcion == 1)
                verPedidos();
            else if (opcion == 2)
                marcarRetirado();
            else if (opcion == 3)
                verCatalogo();
            else if (opcion == 4)
                administrarStock();
            else if (opcion == 5)
                verClientes();
            else if (opcion == 6)
                eliminarCliente();
            else if (opcion == 7)
                agregarEmpleado();
            else if (opcion == 8)
                verEmpleados();
            else if (opcion == 9)
                salir = true;
            else
                Consola.mostrarError("Opcion invalida.");

            if (!salir)
                Consola.pausar();
        }
    }

    private void verPedidos() {
        Consola.mostrarMensaje("\n--- Todos los pedidos ---");
        if (sistema.getPedidos().estaVacio()) {
            Consola.mostrarMensaje("Todavia no hay pedidos.");
            return;
        }
        for (Pedido pedido : sistema.getPedidos()) {

            Consola.mostrarMensaje(
                    pedido.toString().replace(
                            pedido.getEstado().getTexto(),
                            colorEstado(pedido) +
                                    pedido.getEstado().getTexto() +
                                    ColoresConsola.RESET
                    )
            );
        }
    }

    // Devuelve el color correspondiente al estado del pedido
    private String colorEstado(Pedido pedido) {

        switch (pedido.getEstado()) {
            case PRODUCCION:
                return ColoresConsola.DORADO;

            case IMPRESION:
                return ColoresConsola.TURQUESA;

            case FINALIZADO:
                return ColoresConsola.VERDE;

            case RETIRADO:
                return ColoresConsola.GRIS;

            default:
                return ColoresConsola.RESET;
        }
    }

    // Administracion solo puede pasar a retirado los pedidos finalizados, esa regla la controla el propio empleado
    private void marcarRetirado() {

        int id = Consola.leerEnteroOCancelar("Numero de pedido");

        if (id == 0)
            return;

        try {

            sistema.cambiarEstadoPedido(id, empleado);

            Consola.mostrarMensaje("Pedido #" + id + " marcado como retirado.");

        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo guardar en la base de datos: " + e.getMessage());
        }
    }


    private void verCatalogo() {

        Consola.mostrarMensaje(
                "\n" + ColoresConsola.TURQUESA +
                        "========== CATALOGO DE PRODUCTOS ==========" +
                        ColoresConsola.RESET
        );

        if (sistema.getProductos().estaVacio()) {
            Consola.mostrarMensaje("Todavia no hay productos cargados.");
            return;
        }

        for (Producto producto : sistema.getProductos()) {

            Consola.mostrarMensaje(
                    ColoresConsola.TURQUESA + producto.getCodigo() +
                            ColoresConsola.RESET + " | " +

                            ColoresConsola.DORADO + producto.getNombre() +
                            ColoresConsola.RESET + " | Stock: " +

                            ColoresConsola.VERDE + producto.getStock() +
                            ColoresConsola.RESET + " | Precio: " +

                            ColoresConsola.GRIS + "$" +
                            String.format("%.2f", producto.getPrecio()) +
                            ColoresConsola.RESET
            );
        }
    }

    private void administrarStock() {
        Consola.mostrarMensaje("\n--- Administrar stock ---");
        Consola.mostrarMensaje("1. Reponer stock de un producto");
        Consola.mostrarMensaje("2. Agregar un producto nuevo");
        Consola.mostrarMensaje("3. Volver");
        int opcion = Consola.leerEntero("Opcion: ");

        if (opcion == 1)
            reponerStock();
        else if (opcion == 2)
            agregarProducto();
        else if (opcion != 3)
            Consola.mostrarError("Opcion invalida.");
    }

    private void reponerStock() {
        verCatalogo();
        String codigo = Consola.leerCodigoProducto(sistema);
        if (codigo == null)
            return;
        int cantidad = Consola.leerEnteroOCancelar("Unidades a sumar");
        if (cantidad == 0)
            return;

        try {
            sistema.reponerStock(codigo, cantidad);
            Consola.mostrarMensaje("Stock actualizado.");
        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo guardar en la base de datos: " + e.getMessage());
        }
    }

    private void agregarProducto() {
        String codigo = Consola.leerTextoNoVacio("Codigo", "Codigo: ", 15);
        String nombre = Consola.leerTextoNoVacio("Nombre", "Nombre: ", 50);
        String descripcion = Consola.leerTextoNoVacio("Descripcion", "Descripcion: ", 100);
        int stock = Consola.leerEnteroOCancelar("Stock inicial");
        if (stock == 0)
            return;

        double precio = Consola.leerDecimal("Precio: ");
        try {
            sistema.registrarProducto(new Producto(codigo, nombre, descripcion, stock, precio));
            Consola.mostrarMensaje("Producto agregado al catalogo.");
        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo guardar en la base de datos: " + e.getMessage());
        }
    }

    private void verClientes() {

        Consola.mostrarMensaje(
                "\n" + ColoresConsola.TURQUESA +
                        "========== CLIENTES REGISTRADOS ==========" +
                        ColoresConsola.RESET
        );

        if (sistema.getClientes().estaVacio()) {
            Consola.mostrarMensaje("Todavia no hay clientes registrados.");
            return;
        }

        for (Cliente cliente : sistema.getClientes()) {

            Consola.mostrarMensaje(
                    ColoresConsola.TURQUESA + cliente.getDni() +
                            ColoresConsola.RESET + " | " +

                            ColoresConsola.DORADO + cliente.getNombre() +
                            ColoresConsola.RESET + " | " +

                            ColoresConsola.VERDE + cliente.getTipo().toUpperCase() +
                            ColoresConsola.RESET + " | " +

                            ColoresConsola.GRIS + cliente.getTelefono() +
                            " | " + cliente.getEmail() +
                            " | " + cliente.getDireccion() +
                            ColoresConsola.RESET
            );
        }
    }

    private void eliminarCliente() {
        String dni = Consola.leerTexto("DNI del cliente a eliminar: ");
        try {
            sistema.eliminarCliente(dni);
            Consola.mostrarMensaje("Cliente eliminado.");
        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo eliminar de la base de datos: " + e.getMessage());
        }
    }

    // Crea un empleado del puesto elegido, si algun dato no es valido se informa el error
    private void agregarEmpleado() {
        Consola.mostrarMensaje("\n--- Agregar empleado ---");
        Consola.mostrarMensaje("Puesto:");
        Consola.mostrarMensaje("1. Produccion");
        Consola.mostrarMensaje("2. Calidad");
        Consola.mostrarMensaje("3. Administracion");
        int puesto = Consola.leerEntero("Opcion: ");
        if (puesto < 1 || puesto > 3) {
            Consola.mostrarError("Puesto invalido.");
            return;
        }

        String dni = Consola.leerDni("DNI: ");
        String nombre = Consola.leerNombre("Nombre y apellido: ");
        String telefono = Consola.leerTelefono("Telefono: ");
        String email = Consola.leerEmail("Email: ");
        String legajo = Consola.leerLegajo("Legajo: ");

        try {
            Empleado nuevo;
            if (puesto == 1)
                nuevo = new EmpleadoProduccion(dni, nombre, telefono, email, legajo);
            else if (puesto == 2)
                nuevo = new EmpleadoCalidad(dni, nombre, telefono, email, legajo);
            else
                nuevo = new EmpleadoAdministracion(dni, nombre, telefono, email, legajo);
            sistema.registrarEmpleado(nuevo);
            Consola.mostrarMensaje("Empleado registrado. Ya puede ingresar con su legajo.");
        } catch (SistemaException e) {
            Consola.mostrarError(e.getMessage());
        } catch (SQLException e) {
            Consola.mostrarError("No se pudo guardar en la base de datos: " + e.getMessage());
        }
    }

    private void verEmpleados() {

        Consola.mostrarMensaje(
                "\n" + ColoresConsola.TURQUESA +
                        "========== EMPLEADOS REGISTRADOS ==========" +
                        ColoresConsola.RESET
        );

        if (sistema.getEmpleados().estaVacio()) {
            Consola.mostrarMensaje("Todavia no hay empleados registrados.");
            return;
        }

        for (Empleado empleado : sistema.getEmpleados()) {

            Consola.mostrarMensaje(
                    ColoresConsola.TURQUESA + empleado.getLegajo() +
                            ColoresConsola.RESET + " | " +

                            ColoresConsola.DORADO + empleado.getNombre() +
                            ColoresConsola.RESET + " | " +

                            ColoresConsola.VERDE + empleado.getPuesto().toUpperCase() +
                            ColoresConsola.RESET + " | DNI: " +

                            ColoresConsola.GRIS + empleado.getDni() +
                            " | " + empleado.getTelefono() +
                            " | " + empleado.getEmail() +
                            ColoresConsola.RESET
            );
        }
    }
}