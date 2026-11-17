package tresde.dao;
import tresde.modelo.Persona;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

//Permite el acceso a la tabla persona, que guarda los datos que comparten clientes y empleados. ClienteDao y EmpleadoDao la usan para guardar la parte común
public class PersonaDao {
    public void insertar(Persona persona) throws SQLException {
        String sql = "INSERT INTO persona (dni, nombre, telefono, email) VALUES (?, ?, ?, ?)";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, persona.getDni());
            ps.setString(2, persona.getNombre());
            ps.setString(3, persona.getTelefono());
            ps.setString(4, persona.getEmail());
            ps.executeUpdate();
        }
    }

    public void actualizar(Persona persona) throws SQLException {
        String sql = "UPDATE persona SET nombre = ?, telefono = ?, email = ? WHERE dni = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getTelefono());
            ps.setString(3, persona.getEmail());
            ps.setString(4, persona.getDni());
            ps.executeUpdate();
        }
    }

    public void eliminar(String dni) throws SQLException {
        String sql = "DELETE FROM persona WHERE dni = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, dni);
            ps.executeUpdate();
        }
    }
}
