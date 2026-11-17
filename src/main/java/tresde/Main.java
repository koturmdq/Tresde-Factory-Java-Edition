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


//public class Main {

//    public static void main(String[] args) {
//        System.out.println("=== TresDe Factory ===");
//        EmpleadoDao dao = new EmpleadoDao();
//        try {
//            Empleado e1 = new EmpleadoProduccion("30111222", "Ana Lopez", "2234000001",
//                    "ana@gmail.com", "100001");
//            Empleado e2 = new EmpleadoCalidad("30333444", "Luis Gomez", "2234000002",
//                    "luis@gmail.com", "100002");
//
//            dao.insertar(e1);
//            dao.insertar(e2);
//
//            System.out.println("Todos los empleados:");
//            for (Empleado e : dao.listar())
//                System.out.println(e + "  -> " + e.getRol());
//
//            dao.eliminar("100001");
//            dao.eliminar("100002");
//            System.out.println("Eliminados. Quedan " + dao.listar().size() + " empleados.");
//        } catch (SQLException e) {
//            System.out.println("Error de base de datos: " + e.getMessage());
//        } catch (SistemaException e) {
//            System.out.println("Error: " + e.getMessage());
//        } finally {
//            ConexionDB.cerrar();
//        }
//    }
//}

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
