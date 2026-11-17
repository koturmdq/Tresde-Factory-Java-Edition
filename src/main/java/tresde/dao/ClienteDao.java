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

//Acceso a los datos de los clientes, implementa la interfaz genérica Dao: T es Cliente y la
//clave K es el DNI. Los datos en comun son dni, nombre, teléfono, email y están en la tabla
//persona y se guardan con PersonaDao
//En la tabla cliente queda solo lo propio del cliente: dirección y tipo

public class ClienteDao implements Dao<Cliente, String> {

    private static final String SELECT = "SELECT p.dni, p.nombre, p.telefono, p.email, c.direccion, c.tipo "
            + "FROM persona p JOIN cliente c ON p.dni = c.dni";

    private final PersonaDao personaDao = new PersonaDao();

    @Override
    public void insertar(Cliente cliente) throws SQLException {
        personaDao.insertar(cliente);
        String sql = "INSERT INTO cliente (dni, direccion, tipo) VALUES (?, ?, ?)";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getDni());
            ps.setString(2, cliente.getDireccion());
            ps.setString(3, cliente.getTipo());
            ps.executeUpdate();
        } catch (SQLException e) {
            personaDao.eliminar(cliente.getDni());
            throw e;
        }
    }

    // Devuelve el cliente con ese DNI o null si no existe
    @Override
    public Cliente buscarPorId(String dni) throws SQLException {
        String sql = SELECT + " WHERE p.dni = ?";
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
        List<Cliente> clientes = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(SELECT);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                clientes.add(armarCliente(rs));
        }
        return clientes;
    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {
        personaDao.actualizar(cliente);
        String sql = "UPDATE cliente SET direccion = ?, tipo = ? WHERE dni = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, cliente.getDireccion());
            ps.setString(2, cliente.getTipo());
            ps.setString(3, cliente.getDni());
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
        personaDao.eliminar(dni);
    }

    //Convierte la fila actual del ResultSet en un objeto Cliente y según el tipo crea un cliente
//mayorista o minorista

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
