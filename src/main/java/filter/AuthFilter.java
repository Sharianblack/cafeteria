package filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

// Protegemos todas las rutas de la app, excepto el login y recursos estáticos
@WebFilter(urlPatterns = {"/productos", "/formulario", "/productos.jsp", "/formulario.jsp"})
public class AuthFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        // Verificamos si existe la sesión y si el atributo "usuario" está guardado
        boolean loginPrincipal = (session != null && session.getAttribute("usuario") != null);

        if (loginPrincipal) {
            // Si está logueado, continúa su camino sin problemas
            chain.doFilter(request, response);
        } else {
            // Si no está logueado, lo mandamos de una al login.jsp
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }

    @Override
    public void destroy() {}
}