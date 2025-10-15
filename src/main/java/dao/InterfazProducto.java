package dao;

import model.Productos;

import java.util.List;

public interface InterfazProducto {

    public int CrearProducto(String nombre, String precio, String descripcion);
    List<Productos> ObtenerTodos(); // Tipado de la lista agregado
    boolean EliminarProducto(int id);
}
