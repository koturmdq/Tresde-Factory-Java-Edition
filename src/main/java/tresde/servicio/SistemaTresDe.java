package tresde.servicio;

import tresde.dao.ClienteDao;
import tresde.dao.EmpleadoDao;
import tresde.dao.PedidoDao;
import tresde.dao.ProductoDao;
import tresde.excepciones.ClienteNoEncontradoException;
import tresde.excepciones.ProductoNoEncontradoException;
import tresde.generico.Catalogo;
import tresde.modelo.Cliente;
import tresde.modelo.Empleado;
import tresde.modelo.Pedido;
import tresde.modelo.Persona;
import tresde.modelo.Producto;

import java.sql.SQLException;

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

    public SistemaTresDe() throws SQLException {
        cargarDatos();
    }

    // Lee todas las tablas de la base y llena los Catalogo
    private void cargarDatos() throws SQLException {
        for (Cliente cliente : clienteDao.listar())
            clientes.agregar(cliente);
        for (Empleado empleado : empleadoDao.listar())
            empleados.agregar(empleado);
        for (Producto producto : productoDao.listar())
            productos.agregar(producto);
        for (Pedido pedido : pedidoDao.listar())
            pedidos.agregar(pedido);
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
