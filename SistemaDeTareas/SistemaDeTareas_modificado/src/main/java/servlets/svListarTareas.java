package servlets;

import com.mycompany.sistemadetareas.GestionarTareas;
import com.mycompany.sistemadetareas.Tarea;
import java.io.*;
import java.util.List;
import java.util.stream.Collectors;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet(name = "svListarTareas", urlPatterns = {"/svListarTareas"})
public class svListarTareas extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("idUsuario") == null) {
            response.sendRedirect(request.getContextPath() + "/login.jsp");
            return;
        }

        int idUsuario = (int) session.getAttribute("idUsuario");
        String rutaTxt = getRutaArchivo("tareas.txt");

        GestionarTareas gestor = new GestionarTareas();
        gestor.cargarTareas(rutaTxt);

        // Parámetro de ordenamiento
        String ordenar = request.getParameter("ordenar");

        List<Tarea> todas;
        if ("fecha".equals(ordenar)) {
            todas = gestor.listarPorUsuarioOrdenadoPorFecha(idUsuario);
        } else {
            todas = gestor.listarPorUsuario(idUsuario);
        }

        // Filtro por estado (viene del parametro "filtro")
        String filtro = request.getParameter("filtro");
        if (filtro == null) filtro = "Todas";

        List<Tarea> tareas;
        if ("Todas".equals(filtro)) {
            tareas = todas;
        } else {
            final String f = filtro;
            tareas = todas.stream()
                    .filter(t -> t.getEstado().equals(f))
                    .collect(Collectors.toList());
        }

        // Mensaje desde redireccionamiento de svAccionesLista
        String mensajeUrl = request.getParameter("mensaje");
        if (mensajeUrl != null && !mensajeUrl.isEmpty()) {
            request.setAttribute("mensaje", mensajeUrl);
        }

        // Contadores para las pestanas
        long countPendiente  = todas.stream().filter(t -> "Pendiente".equals(t.getEstado())).count();
        long countEnProceso  = todas.stream().filter(t -> "En Proceso".equals(t.getEstado())).count();
        long countCompletada = todas.stream().filter(t -> "Completada".equals(t.getEstado())).count();

        request.setAttribute("tareas", tareas);
        request.setAttribute("filtro", filtro);
        request.setAttribute("ordenar", ordenar != null ? ordenar : "");
        request.setAttribute("totalTodas",     todas.size());
        request.setAttribute("totalPendiente", countPendiente);
        request.setAttribute("totalEnProceso", countEnProceso);
        request.setAttribute("totalCompletada",countCompletada);

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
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
