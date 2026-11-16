package tresde;

import tresde.dao.ConexionDB;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== TresDe Factory ===");
        try {
            ConexionDB.getConexion();
            System.out.println("Conexion con MySQL correcta.");
        } catch (SQLException e) {
            System.out.println("Error de base de datos: " + e.getMessage());
        } finally {
            ConexionDB.cerrar();
        }
    }
}