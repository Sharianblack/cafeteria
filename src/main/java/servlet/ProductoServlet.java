package servlet;

import model.Producto;
import repository.CategoriaRepository;
import repository.ProductoRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    private final ProductoRepository prodRepo = new ProductoRepository();
    private final CategoriaRepository catRepo = new CategoriaRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");
        if (accion == null) accion = "listar";

        try {
            switch (accion) {
                case "listar":
                    List<Producto> lista = prodRepo.listar();
                    request.setAttribute("productos", lista);
                    // Pasamos las categorías también por si se necesitan mapear nombres
                    request.setAttribute("categorias", catRepo.listar());
                    request.getRequestDispatcher("/productos.jsp").forward(request, response);
                    break;

                case "nuevo":
                    request.setAttribute("categorias", catRepo.listar());
                    request.setAttribute("producto", new Producto()); // Producto vacío para el formulario
                    request.getRequestDispatcher("/formulario.jsp").forward(request, response);
                    break;

                case "editar":
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Producto pEditar = prodRepo.porId(idEditar);
                    request.setAttribute("producto", pEditar);
                    request.setAttribute("categorias", catRepo.listar());
                    request.getRequestDispatcher("/formulario.jsp").forward(request, response);
                    break;

                case "eliminar":
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    prodRepo.eliminar(idEliminar);
                    response.sendRedirect(request.getContextPath() + "/productos");
                    break;
            }
        } catch (SQLException e) {
            throw new ServletException("Error en la persistencia de datos", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Obtenemos los parámetros enviados desde formulario.jsp
        String idStr = request.getParameter("id");
        String nombre = request.getParameter("nombre");
        double precio = Double.parseDouble(request.getParameter("precio"));
        int idCategoria = Integer.parseInt(request.getParameter("id_categoria"));
        String fechaStr = request.getParameter("fecha_elaboracion");
        // Si viene el check del estado es true, sino false
        boolean estado = request.getParameter("estado") != null;

        int id = (idStr != null && !idStr.isEmpty()) ? Integer.parseInt(idStr) : 0;

        // Parsear la fecha de HTML (yyyy-MM-dd) a java.util.Date
        Date fechaElaboracion = null;
        if (fechaStr != null && !fechaStr.isEmpty()) {
            try {
                fechaElaboracion = new SimpleDateFormat("yyyy-MM-dd").parse(fechaStr);
            } catch (ParseException e) {
                fechaElaboracion = new Date(); // Fallback por defecto
            }
        }

        // Instanciamos el modelo con los datos recolectados
        Producto producto = new Producto(id, nombre, precio, idCategoria, fechaElaboracion, estado);

        try {
            // Guardamos (Inserta o Actualiza automáticamente según el ID)
            prodRepo.guardar(producto);
            response.sendRedirect(request.getContextPath() + "/productos");
        } catch (SQLException e) {
            throw new ServletException("Error al guardar el producto", e);
        }
    }
}