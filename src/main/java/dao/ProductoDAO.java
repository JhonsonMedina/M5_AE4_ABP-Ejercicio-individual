package dao;

import bd.ConexionDB;
import model.Productos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO implements InterfazProducto {

    @Override
    public int CrearProducto(String nombre, String precio, String descripcion) {
        // Validación simple
        if (nombre == null || precio == null || descripcion == null) {
            throw new IllegalArgumentException("Ningún campo debe ser nulo");
        }

        String sql = "INSERT INTO productos (nombre, precio, descripcion) VALUES (?, ?, ?)";
        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, nombre);
            ps.setString(2, precio);
            ps.setString(3, descripcion);
            int filas = ps.executeUpdate();
            if (filas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) return rs.getInt(1);
                }
            }
            return 0; // Retorna 0 si no se insertó ningún producto
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting product", e);
        }
    }

    @Override
    public List<Productos> ObtenerTodos() {
        String sql = "SELECT id, nombre, precio, descripcion FROM productos ORDER BY id";
        List<Productos> lista = new ArrayList<>();
        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Productos(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("precio"),
                        rs.getString("descripcion")
                ));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error listing products", e);
        }
        return lista;
    }

    @Override
    public boolean EliminarProducto(int id) {
        if (id <= 0) { // Validación simple
            throw new IllegalArgumentException("ID must be greater than 0");
        }
        String sql = "DELETE FROM productos WHERE id = ?";
        try (PreparedStatement ps = ConexionDB.getInstancia().getConexion().prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            return filas > 0; // Retorna true si se eliminó al menos un producto
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting product", e);
        }
    }
}
