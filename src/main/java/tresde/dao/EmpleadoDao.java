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

public class EmpleadoDao implements Dao<Empleado, String> {

    private static final String SELECT = "SELECT p.dni, p.nombre, p.telefono, p.email, e.legajo, e.puesto "
            + "FROM persona p JOIN empleado e ON p.dni = e.dni";

    private final PersonaDao personaDao = new PersonaDao();

    @Override
    public void insertar(Empleado empleado) throws SQLException {
        personaDao.insertar(empleado);
        String sql = "INSERT INTO empleado (dni, legajo, puesto) VALUES (?, ?, ?)";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, empleado.getDni());
            ps.setString(2, empleado.getLegajo());
            ps.setString(3, empleado.getPuesto());
            ps.executeUpdate();
        } catch (SQLException e) {
            personaDao.eliminar(empleado.getDni());
            throw e;
        }
    }

    @Override
    public Empleado buscarPorId(String legajo) throws SQLException {
        String sql = SELECT + " WHERE e.legajo = ?";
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
        List<Empleado> empleados = new ArrayList<>();
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(SELECT);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                empleados.add(armarEmpleado(rs));
        }
        return empleados;
    }

    // La tabla empleado se identifica por dni, asi tambien se puede cambiar el legajo
    @Override
    public void actualizar(Empleado empleado) throws SQLException {
        personaDao.actualizar(empleado);
        String sql = "UPDATE empleado SET legajo = ?, puesto = ? WHERE dni = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, empleado.getLegajo());
            ps.setString(2, empleado.getPuesto());
            ps.setString(3, empleado.getDni());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String legajo) throws SQLException {
        Empleado empleado = buscarPorId(legajo);
        if (empleado == null)
            return;

        String sql = "DELETE FROM empleado WHERE legajo = ?";
        Connection con = ConexionDB.getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, legajo);
            ps.executeUpdate();
        }
        personaDao.eliminar(empleado.getDni());
    }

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
