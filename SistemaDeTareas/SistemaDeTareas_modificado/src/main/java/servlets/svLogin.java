package servlets;

import com.mycompany.sistemadetareas.GestionarUsuarios;
import com.mycompany.sistemadetareas.Usuario;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "svLogin", urlPatterns = {"/svLogin"})
public class svLogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String password = request.getParameter("password");

            String rutaTxt = getRutaArchivo("usuarios.txt");
            inicializarUsuarios(rutaTxt);

            GestionarUsuarios gestor = new GestionarUsuarios();
            Usuario usuario = gestor.validarLogin(id, password, rutaTxt);

            if (usuario != null) {
                HttpSession session = request.getSession();
                session.setAttribute("idUsuario", usuario.getId());
                session.setAttribute("nombreUsuario", usuario.getNombre());
                response.sendRedirect(request.getContextPath() + "/svListarTareas");
            } else {
                request.setAttribute("mensaje", "ID o contraseña incorrectos");
                request.getRequestDispatcher("login.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("mensaje", "Error en el login: " + e.getMessage());
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }

    private String getRutaArchivo(String nombre) {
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
