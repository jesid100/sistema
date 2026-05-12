package servlets;

import com.mycompany.sistemadetareas.GestionarTareas;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "svEliminarTarea", urlPatterns = {"/svEliminarTarea"})
public class svEliminarTarea extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("idUsuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String rutaTxt = getRutaArchivo("tareas.txt");

            GestionarTareas gestor = new GestionarTareas();
            gestor.eliminarTarea(id, rutaTxt);

            response.sendRedirect(request.getContextPath() + "/svListarTareas");

        } catch (IOException | NumberFormatException e) {
            response.sendRedirect(request.getContextPath() + "/svListarTareas");
        }
    }

    private String getRutaArchivo(String nombre) throws IOException {
        String base = getServletContext().getRealPath("/");
        File dataDir = new File(base, "data");
        if (!dataDir.exists()) dataDir.mkdirs();
        File f = new File(dataDir, nombre);
        if (!f.exists()) f.createNewFile();
        return f.getAbsolutePath();
    }
}
