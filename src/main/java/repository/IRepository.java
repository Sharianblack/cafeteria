package  repository;

import java.sql.SQLException;
import java.util.List;

public interface IRepository<T> {
    List<T> listar() throws SQLException;
    T porId(int id) throws SQLException;
    void guardar(T t) throws SQLException; // Sirve para Insertar y Actualizar
    void eliminar(int id) throws SQLException;
}