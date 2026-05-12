package servlets;

import com.mycompany.sistemadetareas.GestionarUsuarios;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "svRegistrarUsuario", urlPatterns = {"/svRegistrarUsuario"})
public class svRegistrarUsuario extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(request.getParameter("newId"));
            String nombre = request.getParameter("newNombre").trim();
            String password = request.getParameter("newPassword").trim();
            String confirmar = request.getParameter("confirmarPassword").trim();

            // Validar que las contraseñas coincidan
            if (!password.equals(confirmar)) {
                request.setAttribute("errorRegistro", "Las contrasenas no coinciden");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }
            if (nombre.isEmpty() || password.isEmpty()) {
                request.setAttribute("errorRegistro", "Nombre y contrasena no pueden estar vacios");
                request.getRequestDispatcher("login.jsp").forward(request, response);
                return;
            }

            String rutaTxt = getRutaArchivo("usuarios.txt");
            inicializarUsuarios(rutaTxt);

            GestionarUsuarios gestor = new GestionarUsuarios();
            String resultado = gestor.registrarUsuario(id, nombre, password, rutaTxt);

            if ("ok".equals(resultado)) {
                request.setAttribute("mensaje", "Usuario registrado correctamente. Ya puedes iniciar sesion.");
            } else {
                request.setAttribute("errorRegistro", resultado);
            }
            request.getRequestDispatcher("login.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("errorRegistro", "El ID debe ser un numero entero");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } catch (IOException | ServletException e) {
            request.setAttribute("errorRegistro", "Error al registrar: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private String getRutaArchivo(String nombre) throws IOException {
        String base = getServletContext().getRealPath("/");
        File dataDir = new File(base, "data");
        if (!dataDir.exists()) dataDir.mkdirs();
        return new File(dataDir, nombre).getAbsolutePath();
    }

    private void inicializarUsuarios(String ruta) throws IOException {
        File f = new File(ruta);
        if (!f.exists()) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
                bw.write("1|Admin|admin123"); bw.newLine();
                bw.write("2|Juan|juan123");   bw.newLine();
                bw.write("3|Maria|maria123"); bw.newLine();
            }
        }
    }
}
