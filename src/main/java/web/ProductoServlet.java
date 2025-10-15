package web;

import dao.ProductoDAO;
import model.Productos; // Asegúrate de que esta clase esté definida correctamente

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductoServlet", urlPatterns = {"/productos"})
public class ProductoServlet extends HttpServlet {

    private final ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Productos> productos = dao.ObtenerTodos(); // Cambiar a ObtenerTodos()
        req.setAttribute("productos", productos);
        req.getRequestDispatcher("/productos.jsp").forward(req, resp);
    }

    // Método para insertar o eliminar producto según la acción enviada desde el cliente
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");

        if ("agregar".equals(action)) {
            String nombre = req.getParameter("nombre");
            String precio = req.getParameter("precio");
            String descripcion = req.getParameter("descripcion");

            if (nombre != null && !nombre.isBlank()
                    && precio != null && !precio.isBlank()
                    && descripcion != null && !descripcion.isBlank()) {
                dao.CrearProducto(nombre, precio, descripcion); // CrearProducto()
            }
            resp.sendRedirect(req.getContextPath() + "/productos"); // Recarga lista

        } else if ("eliminar".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.EliminarProducto(id); // EliminarProducto()
            resp.sendRedirect(req.getContextPath() + "/productos"); // Redirige a la lista
        } else {
            // Aquí puedes manejar otras acciones si las tienes
            resp.sendRedirect(req.getContextPath() + "/productos");
        }
    }


}
