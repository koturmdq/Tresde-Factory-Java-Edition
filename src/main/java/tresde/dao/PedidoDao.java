package tresde.dao;

import tresde.modelo.Cliente;
import tresde.modelo.EstadoPedido;
import tresde.modelo.Pedido;
import tresde.modelo.Producto;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// Acceso a la tabla pedido de la base de datos, implementa la interfaz genérica Dao: T es
//Pedido y la clave K es el id. El pedido guarda solo el DNI del cliente y el código del
//producto, para armarlo de nuevo se usan ClienteDao y ProductoDao

public class PedidoDao implements Dao<Pedido, Integer> {

    private final ClienteDao clienteDao = new ClienteDao();
    private final ProductoDao productoDao = new ProductoDao();

    // El id lo genera la base de datos, despues de insertar se lo cargamos al pedido
    @Override
    public void insertar(Pedido pedido) throws SQLException {
        String sql = "INSERT INTO pedido (fecha, dni_cliente, codigo_producto, cantidad, precio_unitario, total, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDate(1, Date.valueOf(pedido.getFecha()));
            ps.setString(2, pedido.getCliente().getDni());
            ps.setString(3, pedido.getProducto().getCodigo());
            ps.setInt(4, pedido.getCantidad());
            ps.setDouble(5, pedido.getPrecioUnitario());
            ps.setDouble(6, pedido.getTotal());
            ps.setString(7, pedido.getEstado().getTexto());
            ps.executeUpdate();
            try (ResultSet claves = ps.getGeneratedKeys()) {
                if (claves.next())
                    pedido.setIdPedido(claves.getInt(1));
            }
        }
    }

    // Devuelve el pedido con ese id o null si no existe
    @Override
    public Pedido buscarPorId(Integer id) throws SQLException {
        String sql = "SELECT id_pedido, fecha, dni_cliente, codigo_producto, cantidad, precio_unitario, total, estado "
                + "FROM pedido WHERE id_pedido = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return armarPedido(rs);
                return null;
            }
        }
    }

    @Override
    public List<Pedido> listar() throws SQLException {
        String sql = "SELECT id_pedido, fecha, dni_cliente, codigo_producto, cantidad, precio_unitario, total, estado "
                + "FROM pedido";
        List<Pedido> pedidos = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                pedidos.add(armarPedido(rs));
        }
        return pedidos;
    }

    // Todos los pedidos de un cliente, para su historial
    public List<Pedido> listarPorCliente(String dni) throws SQLException {
        String sql = "SELECT id_pedido, fecha, dni_cliente, codigo_producto, cantidad, precio_unitario, total, estado "
                + "FROM pedido WHERE dni_cliente = ?";
        List<Pedido> pedidos = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    pedidos.add(armarPedido(rs));
            }
        }
        return pedidos;
    }

    // Todos los pedidos que están en un estado, para que cada empleado vea los que le tocan
    public List<Pedido> listarPorEstado(EstadoPedido estado) throws SQLException {
        String sql = "SELECT id_pedido, fecha, dni_cliente, codigo_producto, cantidad, precio_unitario, total, estado "
                + "FROM pedido WHERE estado = ?";
        List<Pedido> pedidos = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estado.getTexto());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next())
                    pedidos.add(armarPedido(rs));
            }
        }
        return pedidos;
    }

    // Un pedido solo cambia de estado, el resto de los datos no se modifica
    @Override
    public void actualizar(Pedido pedido) throws SQLException {
        String sql = "UPDATE pedido SET estado = ? WHERE id_pedido = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, pedido.getEstado().getTexto());
            ps.setInt(2, pedido.getIdPedido());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(Integer id) throws SQLException {
        String sql = "DELETE FROM pedido WHERE id_pedido = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Convierte la fila actual del ResultSet en un Pedido, busca el cliente y el producto con sus DAO
    private Pedido armarPedido(ResultSet rs) throws SQLException {
        Cliente cliente = clienteDao.buscarPorId(rs.getString("dni_cliente"));
        Producto producto = productoDao.buscarPorId(rs.getString("codigo_producto"));
        if (cliente == null || producto == null)
            throw new SQLException("El pedido " + rs.getInt("id_pedido") + " apunta a un cliente o producto que no existe.");

        return new Pedido(rs.getInt("id_pedido"), rs.getDate("fecha").toLocalDate(), cliente, producto,
                rs.getInt("cantidad"), rs.getDouble("precio_unitario"), rs.getDouble("total"),
                estadoDesdeTexto(rs.getString("estado")));
    }

    // Convierte el texto guardado en la base ("Produccion", "Impresion", ...) en el estado correspondiente
    private EstadoPedido estadoDesdeTexto(String texto) throws SQLException {
        if (texto.equals(EstadoPedido.PRODUCCION.getTexto()))
            return EstadoPedido.PRODUCCION;
        if (texto.equals(EstadoPedido.IMPRESION.getTexto()))
            return EstadoPedido.IMPRESION;
        if (texto.equals(EstadoPedido.FINALIZADO.getTexto()))
            return EstadoPedido.FINALIZADO;
        if (texto.equals(EstadoPedido.RETIRADO.getTexto()))
            return EstadoPedido.RETIRADO;
        throw new SQLException("Estado de pedido desconocido en la base: " + texto);
    }
}
