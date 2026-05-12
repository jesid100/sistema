package servlets;

import com.mycompany.sistemadetareas.GestionarTareas;
import java.io.*;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "svAccionesLista", urlPatterns = {"/svAccionesLista"})
public class svAccionesLista extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("idUsuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        String accion = request.getParameter("accion");
        String rutaTxt = getRutaArchivo("tareas.txt");
        int idUsuario = (int) session.getAttribute("idUsuario");

        GestionarTareas gestor = new GestionarTareas();
        gestor.cargarTareas(rutaTxt);

        String mensaje = "";

        if ("eliminarPrimera".equals(accion)) {
            gestor.eliminarPrimeraDeUsuario(idUsuario, rutaTxt);
            mensaje = gestor.getMensaje();
        } else if ("eliminarUltima".equals(accion)) {
            gestor.eliminarUltimaDeUsuario(idUsuario, rutaTxt);
            mensaje = gestor.getMensaje();
        } else if ("ordenarFecha".equals(accion)) {
            // El ordenamiento se hace en el listado, se pasa como parámetro
            response.sendRedirect(request.getContextPath() + "/svListarTareas?ordenar=fecha");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/svListarTareas?mensaje=" +
                java.net.URLEncoder.encode(mensaje, "UTF-8"));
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
