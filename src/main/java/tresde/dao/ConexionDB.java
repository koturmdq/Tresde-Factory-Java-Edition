
package tresde.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public final class ConexionDB {

    private static Connection conexion;

    private ConexionDB() { }

    public static Connection getConexion() throws SQLException {

        if (conexion == null || conexion.isClosed()) {

            Properties propiedades = new Properties();

            try (FileInputStream archivo =
                         new FileInputStream("config.properties")) {

                propiedades.load(archivo);

            } catch (IOException e) {
                throw new SQLException(
                        "No se pudo cargar config.properties", e);
            }

            String url = propiedades.getProperty("db.url");
            String usuario = propiedades.getProperty("db.user");
            String password = propiedades.getProperty("db.password");

            // Verifico que existan todas las propiedades
            if (url == null || usuario == null || password == null) {
                throw new SQLException(
                        "Faltan propiedades de conexion en config.properties");
            }

            conexion = DriverManager.getConnection(
                    url, usuario, password);
        }

        return conexion;
    }

    public static void cerrar() {
        try {
            if (conexion != null && !conexion.isClosed()) {
                conexion.close();
            }
        } catch (SQLException e) {
            System.out.println(
                    "No se pudo cerrar la conexion: " + e.getMessage());
        }
    }
}
