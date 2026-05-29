package servlet;

import model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String txtUser = request.getParameter("username");
        String txtPass = request.getParameter("password");

        // Validación de credenciales de prueba
        if ("admin".equals(txtUser) && "admin123".equals(txtPass)) {
            // Creamos el objeto del modelo
            Usuario usuario = new Usuario(1, txtUser, txtPass);

            // Creamos la sesión del servidor y guardamos al usuario
            HttpSession session = request.getSession(true);
            session.setAttribute("usuario", usuario);

            // Redirigimos al controlador de productos para ver la lista
            response.sendRedirect(request.getContextPath() + "/productos");
        } else {
            // Si falla, lo mandamos de vuelta al login con un mensaje de error
            request.setAttribute("error", "Credenciales incorrectas, mijo.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
        }
    }
}