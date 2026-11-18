package tresde.servicio;

import tresde.dao.ClienteDao;
import tresde.dao.EmpleadoDao;
import tresde.dao.PedidoDao;
import tresde.dao.ProductoDao;
import tresde.excepciones.ClienteNoEncontradoException;
import tresde.excepciones.DatoInvalidoException;
import tresde.excepciones.ProductoNoEncontradoException;
import tresde.excepciones.CambioEstadoInvalidoException;
import tresde.excepciones.StockInsuficienteException;
import tresde.generico.Catalogo;
import tresde.modelo.Cliente;
import tresde.modelo.Empleado;
import tresde.modelo.Pedido;
import tresde.modelo.Persona;
import tresde.modelo.Producto;
import tresde.modelo.EstadoPedido;
import tresde.ui.PantallaBienvenida;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


// Esta es la clase central del sistema, la usan los menus para trabajar con clientes,
//empleados, productos y pedidos

public class SistemaTresDe {

    private final ClienteDao clienteDao = new ClienteDao();
    private final EmpleadoDao empleadoDao = new EmpleadoDao();
    private final ProductoDao productoDao = new ProductoDao();
    private final PedidoDao pedidoDao = new PedidoDao();

    private final Catalogo<Cliente> clientes = new Catalogo<>();
    private final Catalogo<Empleado> empleados = new Catalogo<>();
    private final Catalogo<Producto> productos = new Catalogo<>();
    private final Catalogo<Pedido> pedidos = new Catalogo<>();

    public SistemaTresDe(PantallaBienvenida pantalla) throws SQLException {
        cargarDatos(pantalla);
    }

    // Lee todas las tablas de la base y llena los Catalogo
    private void cargarDatos(PantallaBienvenida pantalla) throws SQLException {

        for (Cliente cliente : clienteDao.listar())
            clientes.agregar(cliente);

        pantalla.actualizarProgreso(25, "Clientes cargados...");

        for (Empleado empleado : empleadoDao.listar())
            empleados.agregar(empleado);

        pantalla.actualizarProgreso(50, "Empleados cargados...");

        for (Producto producto : productoDao.listar())
            productos.agregar(producto);

        pantalla.actualizarProgreso(75, "Productos cargados...");

        for (Pedido pedido : pedidoDao.listar())
            pedidos.agregar(pedido);

        pantalla.actualizarProgreso(100, "Pedidos cargados...");
    }

    public Cliente buscarCliente(String dni) throws ClienteNoEncontradoException {
        for (Cliente cliente : clientes) {
            if (cliente.getDni().equals(dni))
                return cliente;
        }
        throw new ClienteNoEncontradoException("No existe un cliente con DNI " + dni + ".");
    }

    public Producto buscarProducto(String codigo) throws ProductoNoEncontradoException {
        for (Producto producto : productos) {
            if (producto.getCodigo().equals(codigo))
                return producto;
        }
        throw new ProductoNoEncontradoException("No existe un producto con codigo " + codigo + ".");
    }

    // Los clientes ingresan con su DNI y los empleados con su legajo
    // Devuelve la persona que corresponde, o null si no hay nadie con ese dato

    // Indica si ya hay una persona (cliente o empleado) registrada con ese DNI
    public boolean existeDni(String dni) {
        for (Cliente cliente : clientes) {
            if (cliente.getDni().equals(dni))
                return true;
        }
        for (Empleado empleado : empleados) {
            if (empleado.getDni().equals(dni))
                return true;
        }
        return false;
    }

    public Persona login(String dato) {
        for (Cliente cliente : clientes) {
            if (cliente.getDni().equals(dato))
                return cliente;
        }
        for (Empleado empleado : empleados) {
            if (empleado.getLegajo().equals(dato))
                return empleado;
        }
        return null;
    }

    // Sirve para el registro, asi se controla que no haya datos repetidos y despues se guarda en la base y en el catalogo

    public void registrarCliente(Cliente cliente) throws SQLException, DatoInvalidoException {
        controlarRepetidos(cliente);
        clienteDao.insertar(cliente);
        clientes.agregar(cliente);
    }

    public void registrarEmpleado(Empleado empleado) throws SQLException, DatoInvalidoException {
        controlarRepetidos(empleado);
        for (Empleado existente : empleados) {
            if (existente.getLegajo().equals(empleado.getLegajo()))
                throw new DatoInvalidoException("Ya existe un empleado con ese legajo.");
        }
        empleadoDao.insertar(empleado);
        empleados.agregar(empleado);
    }

    public void registrarProducto(Producto producto) throws SQLException, DatoInvalidoException {
        for (Producto existente : productos) {
            if (existente.getCodigo().equals(producto.getCodigo()))
                throw new DatoInvalidoException("Ya existe un producto con ese codigo.");
        }
        productoDao.insertar(producto);
        productos.agregar(producto);
    }

    // DNI, telefono y email no pueden repetirse entre todas las personas, sean clientes o
//empleados
    private void controlarRepetidos(Persona nueva) throws DatoInvalidoException {
        for (Cliente cliente : clientes)
            compararConExistente(nueva, cliente);
        for (Empleado empleado : empleados)
            compararConExistente(nueva, empleado);
    }

    private void compararConExistente(Persona nueva, Persona existente) throws DatoInvalidoException {
        if (nueva.getDni().equals(existente.getDni()))
            throw new DatoInvalidoException("Ya existe una persona registrada con ese DNI.");
        if (nueva.getTelefono().equals(existente.getTelefono()))
            throw new DatoInvalidoException("Ya existe una persona registrada con ese telefono.");
        if (nueva.getEmail().equals(existente.getEmail()))
            throw new DatoInvalidoException("Ya existe una persona registrada con ese email.");
    }

    // Crea el pedido del cliente: si hay stock nace FINALIZADO y se descuenta, si no hay
//queda en PRODUCCION

    public Pedido realizarPedido(Cliente cliente, String codigoProducto, int cantidad)
            throws SQLException, ProductoNoEncontradoException, DatoInvalidoException, StockInsuficienteException {
        Producto producto = buscarProducto(codigoProducto);
        Pedido pedido = new Pedido(cliente, producto, cantidad);

        pedidoDao.insertar(pedido);
        pedidos.agregar(pedido);

        if (pedido.getEstado() == EstadoPedido.FINALIZADO) {
            producto.descontarStock(cantidad);
            productoDao.actualizar(producto);
        }
        return pedido;
    }

    public Pedido buscarPedido(int idPedido) throws DatoInvalidoException {
        for (Pedido pedido : pedidos) {
            if (pedido.getIdPedido() == idPedido)
                return pedido;
        }
        throw new DatoInvalidoException("No existe un pedido con el numero " + idPedido + ".");
    }

    // Un empleado avanza el pedido a la etapa siguiente, si su puesto lo permite

    public void cambiarEstadoPedido(int idPedido, Empleado empleado)
            throws SQLException, DatoInvalidoException, CambioEstadoInvalidoException {
        Pedido pedido = buscarPedido(idPedido);
        pedido.avanzarEstado(empleado);
        pedidoDao.actualizar(pedido);
    }

    // Historial de un cliente
    public List<Pedido> pedidosDeCliente(String dni) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido pedido : pedidos) {
            if (pedido.getCliente().getDni().equals(dni))
                resultado.add(pedido);
        }
        return resultado;
    }

    // Pedidos que estan en un estado, por ejemplo los que le tocan a cada empleado
    public List<Pedido> pedidosPorEstado(EstadoPedido estado) {
        List<Pedido> resultado = new ArrayList<>();
        for (Pedido pedido : pedidos) {
            if (pedido.getEstado() == estado)
                resultado.add(pedido);
        }
        return resultado;
    }

    // Suma unidades al stock de un producto y guarda el cambio en la base
    public void reponerStock(String codigo, int cantidad)
            throws SQLException, ProductoNoEncontradoException, DatoInvalidoException {
        Producto producto = buscarProducto(codigo);
        producto.reponerStock(cantidad);
        productoDao.actualizar(producto);
    }

    // Un cliente con pedidos no se puede eliminar, porque esos pedidos quedarian sin cliente
    public void eliminarCliente(String dni)
            throws SQLException, ClienteNoEncontradoException, DatoInvalidoException {
        Cliente cliente = buscarCliente(dni);
        if (!pedidosDeCliente(dni).isEmpty())
            throw new DatoInvalidoException("No se puede eliminar un cliente que tiene pedidos pendientes.");
        clienteDao.eliminar(dni);
        clientes.eliminar(cliente);
    }

    public Catalogo<Cliente> getClientes() {
        return clientes;
    }

    public Catalogo<Empleado> getEmpleados() {
        return empleados;
    }

    public Catalogo<Producto> getProductos() {
        return productos;
    }

    public Catalogo<Pedido> getPedidos() {
        return pedidos;
    }
}
