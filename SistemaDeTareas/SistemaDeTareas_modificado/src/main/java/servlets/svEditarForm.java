package servlets;

import com.mycompany.sistemadetareas.GestionarTareas;
import com.mycompany.sistemadetareas.Tarea;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "svEditarForm", urlPatterns = {"/svEditarForm"})
public class svEditarForm extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("idUsuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String rutaTxt = getRutaArchivo("tareas.txt");

            GestionarTareas gestor = new GestionarTareas();
            gestor.cargarTareas(rutaTxt);
            Tarea tarea = gestor.buscarPorId(id);

            if (tarea == null) {
                response.sendRedirect(request.getContextPath() + "/svListarTareas");
                return;
            }

            request.setAttribute("tarea", tarea);
            request.getRequestDispatcher("editarTarea.jsp").forward(request, response);

        } catch (IOException | NumberFormatException | ServletException e) {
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
