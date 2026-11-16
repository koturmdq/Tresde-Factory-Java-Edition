package tresde;

import tresde.dao.ClienteDao;
import tresde.dao.ConexionDB;
import tresde.excepciones.SistemaException;
import tresde.modelo.Cliente;
import tresde.modelo.ClienteMayorista;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== TresDe Factory ===");
        ClienteDao dao = new ClienteDao();
        try {
            Cliente c = new ClienteMayorista("43401667", "Mateo Sanchez", "2233001290",
                    "mm.sanchez1304@gmail.com", "Av. Juan Jose Paso 1399");

            dao.insertar(c);
            System.out.println("Insertado: " + dao.buscarPorId("43401667"));

            System.out.println("Todos los clientes:");
            for (Cliente cli : dao.listar())
                System.out.println(cli);

            dao.eliminar("43401667");
            System.out.println("Eliminado. Quedan " + dao.listar().size() + " clientes.");
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        } catch (SistemaException e) {
            System.out.println("Dato invalido: " + e.getMessage());
        } finally {
            ConexionDB.cerrar();
        }
    }
}