package tresde.dao;

import tresde.excepciones.SistemaException;
import tresde.modelo.Empleado;
import tresde.modelo.EmpleadoAdministracion;
import tresde.modelo.EmpleadoCalidad;
import tresde.modelo.EmpleadoProduccion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

//Acceso a la tabla empleado de la base de datos, se implementa la interfaz generica Dao, T es Empleado y la clave K es el legajo

public class EmpleadoDao implements Dao<Empleado, String> {

    @Override
    public void insertar(Empleado empleado) throws SQLException {
        String sql = "INSERT INTO empleado (legajo, dni, nombre, telefono, email, puesto) VALUES (?, ?, ?, ?, ?, ?)";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, empleado.getLegajo());
            ps.setString(2, empleado.getDni());
            ps.setString(3, empleado.getNombre());
            ps.setString(4, empleado.getTelefono());
            ps.setString(5, empleado.getEmail());
            ps.setString(6, empleado.getPuesto());
            ps.executeUpdate();
        }
    }

    // Devuelve el empleado con ese legajo, o null si no existe
    @Override
    public Empleado buscarPorId(String legajo) throws SQLException {
        String sql = "SELECT legajo, dni, nombre, telefono, email, puesto FROM empleado WHERE legajo = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, legajo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next())
                    return armarEmpleado(rs);
                return null;
            }
        }
    }

    @Override
    public List<Empleado> listar() throws SQLException {
        String sql = "SELECT legajo, dni, nombre, telefono, email, puesto FROM empleado";
        List<Empleado> empleados = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                empleados.add(armarEmpleado(rs));
        }
        return empleados;
    }

    @Override
    public void actualizar(Empleado empleado) throws SQLException {
        String sql = "UPDATE empleado SET dni = ?, nombre = ?, telefono = ?, email = ?, puesto = ? WHERE legajo = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, empleado.getDni());
            ps.setString(2, empleado.getNombre());
            ps.setString(3, empleado.getTelefono());
            ps.setString(4, empleado.getEmail());
            ps.setString(5, empleado.getPuesto());
            ps.setString(6, empleado.getLegajo());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String legajo) throws SQLException {
        String sql = "DELETE FROM empleado WHERE legajo = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, legajo);
            ps.executeUpdate();
        }
    }

    //Convierte la fila actual del ResultSet en un objeto Empleado y segun el campo puesto crea el tipo de empleado que corresponde
    private Empleado armarEmpleado(ResultSet rs) throws SQLException {
        try {
            String legajo = rs.getString("legajo");
            String dni = rs.getString("dni");
            String nombre = rs.getString("nombre");
            String telefono = rs.getString("telefono");
            String email = rs.getString("email");
            String puesto = rs.getString("puesto");

            if (puesto.equals("produccion"))
                return new EmpleadoProduccion(dni, nombre, telefono, email, legajo);
            if (puesto.equals("calidad"))
                return new EmpleadoCalidad(dni, nombre, telefono, email, legajo);
            if (puesto.equals("administracion"))
                return new EmpleadoAdministracion(dni, nombre, telefono, email, legajo);

            throw new SQLException("Puesto desconocido en la base: " + puesto);
        } catch (SistemaException e) {
            // Si en la base hay un dato que no pasa las validaciones, se informa como error de base
            throw new SQLException("Empleado con datos invalidos en la base: " + e.getMessage(), e);
        }
    }
}