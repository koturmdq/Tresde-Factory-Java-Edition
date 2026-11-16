package tresde.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/tresde?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Argentina/Buenos_Aires";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "[REDACTED]";

    private static Connection conexion;

    private ConexionDB() { }

    //Devuelve la conexion abierta. La crea la primera vez que se pide
    public static Connection getConexion() throws SQLException {
        if (conexion == null || conexion.isClosed())
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
        return conexion;
    }

    // Cierra la conexion si esta abierta
    public static void cerrar() {
        try {
            if (conexion != null && !conexion.isClosed())
                conexion.close();
        } catch (SQLException e) {
            System.out.println("No se pudo cerrar la conexion: " + e.getMessage());
        }
    }
}