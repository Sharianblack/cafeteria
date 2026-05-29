package repository;

import db.DatabaseConnection;
import model.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoRepository implements IRepository<Producto> {

    private Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }

    @Override
    public List<Producto> listar() throws SQLException {
        List<Producto> productos = new ArrayList<>();
        String sql = "SELECT id, nombre, precio, id_categoria, fecha_elaboracion, estado FROM productos";

        try (Statement stmt = getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("id_categoria"),
                        rs.getDate("fecha_elaboracion"),
                        rs.getBoolean("estado")
                );
                productos.add(p);
            }
        }
        return productos;
    }

    @Override
    public Producto porId(int id) throws SQLException {
        String sql = "SELECT id, nombre, precio, id_categoria, fecha_elaboracion, estado FROM productos WHERE id = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Producto(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("id_categoria"),
                            rs.getDate("fecha_elaboracion"),
                            rs.getBoolean("estado")
                    );
                }
            }
        }
        return null;
    }

    @Override
    public void guardar(Producto producto) throws SQLException {
        String sql;
        // Si el id es mayor a 0 significa que el producto ya existe, entonces se ACTUALIZA (Update)
        if (producto.getId() > 0) {
            sql = "UPDATE productos SET nombre=?, precio=?, id_categoria=?, fecha_elaboracion=?, estado=? WHERE id=?";
        } else {
            // Si el id es 0, es un producto NUEVO (Insert)
            sql = "INSERT INTO productos (nombre, precio, id_categoria, fecha_elaboracion, estado) VALUES (?, ?, ?, ?, ?)";
        }

        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setString(1, producto.getNombre());
            stmt.setDouble(2, producto.getPrecio());
            stmt.setInt(3, producto.getIdCategoria());

            // Conversión de java.util.Date a java.sql.Date para SQL Server
            if (producto.getFechaElaboracion() != null) {
                stmt.setDate(4, new java.sql.Date(producto.getFechaElaboracion().getTime()));
            } else {
                stmt.setNull(4, Types.DATE);
            }

            stmt.setBoolean(5, producto.isEstado());

            if (producto.getId() > 0) {
                stmt.setInt(6, producto.getId());
            }

            stmt.executeUpdate();
        }
    }

    @Override
    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM productos WHERE id = ?";
        try (PreparedStatement stmt = getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}