package tresde;

import tresde.dao.ConexionDB;
import tresde.dao.EmpleadoDao;
import tresde.excepciones.SistemaException;
import tresde.modelo.Empleado;
import tresde.modelo.EmpleadoCalidad;
import tresde.modelo.EmpleadoProduccion;
import tresde.servicio.SistemaTresDe;
import tresde.ui.MenuPrincipal;

import java.sql.SQLException;


public class Main {

    public static void main(String[] args) {
        try {
            SistemaTresDe sistema = new SistemaTresDe();
            new MenuPrincipal(sistema).iniciar();
        } catch (SQLException e) {
            System.out.println("No se pudo conectar con la base de datos: " + e.getMessage());
        }
    }
}
