package tresde.dao;

import tresde.excepciones.SistemaException;
import tresde.modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//Con esto accedemos a la tabla producto de la base de datos, implementamos la interfaz generica Dao, donde T es Producto y la clave K es el codigo, un string

public class ProductoDao implements Dao<Producto, String> {

    @Override
    public void insertar(Producto producto) throws SQLException {
        String sql = "INSERT INTO producto (codigo, nombre, descripcion, stock, precio) VALUES (?, ?, ?, ?, ?)";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, producto.getCodigo());
            ps.setString(2, producto.getNombre());
            ps.setString(3, producto.getDescripcion());
            ps.setInt(4, producto.getStock());
            ps.setDouble(5, producto.getPrecio());
            ps.executeUpdate();
        }
    }

    // Devuelve el producto con ese codigo, o null si no existe
    @Override
    public Producto buscarPorId(String codigo) throws SQLException {
        String sql = "SELECT codigo, nombre, descripcion, stock, precio FROM producto WHERE codigo = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return armarProducto(rs);
                return null;
            }
        }
    }

    @Override
    public List<Producto> listar() throws SQLException {
        String sql = "SELECT codigo, nombre, descripcion, stock, precio FROM producto";
        List<Producto> productos = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                productos.add(armarProducto(rs));
        }
        return productos;
    }

    @Override
    public void actualizar(Producto producto) throws SQLException {
        String sql = "UPDATE producto SET nombre = ?, descripcion = ?, stock = ?, precio = ? WHERE codigo = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, producto.getNombre());
            ps.setString(2, producto.getDescripcion());
            ps.setInt(3, producto.getStock());
            ps.setDouble(4, producto.getPrecio());
            ps.setString(5, producto.getCodigo());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM producto WHERE codigo = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    // Transforma la fila actual del ResultSet en un objeto Producto
    private Producto armarProducto(ResultSet rs) throws SQLException {
        try {
            return new Producto(
                    rs.getString("codigo"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getInt("stock"),
                    rs.getDouble("precio"));
        } catch (SistemaException e) {
            throw new SQLException("Producto con datos invalidos en la base: " + e.getMessage(), e);
        }
    }
}