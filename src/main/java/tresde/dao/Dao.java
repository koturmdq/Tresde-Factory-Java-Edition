package tresde.dao;

import java.sql.SQLException;
import java.util.List;

//Interfaz generica de acceso a datos
//@param <T> tipo de la entidad Cliente, Producto, Pedido, Empleado
//@param <K> tipo de su clave String para dni, codigo o legajo e Integer para el id de un pedido

public interface Dao<T, K> {

    void insertar(T objeto) throws SQLException;

    T buscarPorId(K id) throws SQLException;

    List<T> listar() throws SQLException;

    void actualizar(T objeto) throws SQLException;

    void eliminar(K id) throws SQLException;
}