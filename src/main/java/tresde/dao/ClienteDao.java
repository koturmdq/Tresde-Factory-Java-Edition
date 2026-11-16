package tresde.dao;

import tresde.excepciones.SistemaException;
import tresde.modelo.Cliente;
import tresde.modelo.ClienteMayorista;
import tresde.modelo.ClienteMinorista;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//Acceso a la tabla cliente de la base de datos, implementa la interfaz generica Dao: T es Cliente y la clave K es el DNI, un String

public class ClienteDao implements Dao<Cliente, String> {

    @Override
    public void insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (dni, nombre, telefono, direccion, email, tipo) VALUES (?, ?, ?, ?, ?, ?)";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getDireccion());
            ps.setString(5, cliente.getEmail());
            ps.setString(6, cliente.getTipo());
            ps.executeUpdate();
        }
    }

    // Devuelve el cliente con ese DNI o null si no existe
    @Override
    public Cliente buscarPorId(String dni) throws SQLException {
        String sql = "SELECT dni, nombre, telefono, direccion, email, tipo FROM cliente WHERE dni = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return armarCliente(rs);
                return null;
            }
        }
    }

    @Override
    public List<Cliente> listar() throws SQLException {
        String sql = "SELECT dni, nombre, telefono, direccion, email, tipo FROM cliente";
        List<Cliente> clientes = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                clientes.add(armarCliente(rs));
        }
        return clientes;
    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET nombre = ?, telefono = ?, direccion = ?, email = ?, tipo = ? WHERE dni = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getTelefono());
            ps.setString(3, cliente.getDireccion());
            ps.setString(4, cliente.getEmail());
            ps.setString(5, cliente.getTipo());
            ps.setString(6, cliente.getDni());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String dni) throws SQLException {
        String sql = "DELETE FROM cliente WHERE dni = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            ps.executeUpdate();
        }
    }

    //Convierte la fila actual del ResultSet en un objeto Cliente y segun el campo tipo crea un cliente mayorista o minorista

    private Cliente armarCliente(ResultSet rs) throws SQLException {
        try {
            String dni = rs.getString("dni");
            String nombre = rs.getString("nombre");
            String telefono = rs.getString("telefono");
            String email = rs.getString("email");
            String direccion = rs.getString("direccion");

            if (rs.getString("tipo").equals("mayorista"))
                return new ClienteMayorista(dni, nombre, telefono, email, direccion);
            return new ClienteMinorista(dni, nombre, telefono, email, direccion);
        } catch (SistemaException e) {
            throw new SQLException("Cliente con datos invalidos en la base: " + e.getMessage(), e);
        }
    }
}