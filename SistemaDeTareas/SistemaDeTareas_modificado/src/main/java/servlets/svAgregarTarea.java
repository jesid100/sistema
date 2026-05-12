package servlets;

import com.mycompany.sistemadetareas.GestionarTareas;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "svAgregarTarea", urlPatterns = {"/svAgregarTarea"})
public class svAgregarTarea extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String titulo = request.getParameter("titulo");
            String descripcion = request.getParameter("descripcion");
            int prioridad = Integer.parseInt(request.getParameter("prioridad"));
            String fecha = request.getParameter("fecha");
            String estado = request.getParameter("estado");

            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("idUsuario") == null) {
                response.sendRedirect(request.getContextPath() + "/login.jsp");
                return;
            }
            int idUsuario = (int) session.getAttribute("idUsuario");

            String rutaTxt = getRutaArchivo("tareas.txt");

            GestionarTareas gestor = new GestionarTareas();
            gestor.agregarTarea(id, titulo, descripcion, prioridad, fecha, estado, idUsuario, rutaTxt);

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
