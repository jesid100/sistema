<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.sistemadetareas.Tarea"%>
<%
    Tarea tarea = (Tarea) request.getAttribute("tarea");
    if (tarea == null) {
        response.sendRedirect(request.getContextPath() + "/svListarTareas");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Editar Tarea</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="card shadow" style="max-width:600px; margin:auto;">
            <div class="card-header bg-primary text-white">
                <h4>&#9998; Editar Tarea #<%= tarea.getId() %></h4>
            </div>
            <form action="svEditarTarea" method="POST">
                <input type="hidden" name="id" value="<%= tarea.getId() %>">
                <div class="card-body">
                    <div class="mb-3">
                        <label class="form-label fw-bold">Titulo</label>
                        <input type="text" name="titulo" value="<%= tarea.getTitulo() %>" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-bold">Descripcion</label>
                        <textarea name="descripcion" class="form-control" rows="4" required><%= tarea.getDescripcion() %></textarea>
                    </div>
                    <div class="row">
                        <div class="col-md-6 mb-3">
                            <label class="form-label fw-bold">Prioridad</label>
                            <select name="prioridad" class="form-select">
                                <option value="1" <%= tarea.getPrioridad()==1?"selected":"" %>>1 - Alta</option>
                                <option value="2" <%= tarea.getPrioridad()==2?"selected":"" %>>2 - Media</option>
                                <option value="3" <%= tarea.getPrioridad()==3?"selected":"" %>>3 - Baja</option>
                            </select>
                        </div>
                        <div class="col-md-6 mb-3">
                            <label class="form-label fw-bold">Estado</label>
                            <select name="estado" class="form-select">
                                <option value="Pendiente"  <%= "Pendiente".equals(tarea.getEstado())?"selected":"" %>>Pendiente</option>
                                <option value="En Proceso" <%= "En Proceso".equals(tarea.getEstado())?"selected":"" %>>En Proceso</option>
                                <option value="Completada" <%= "Completada".equals(tarea.getEstado())?"selected":"" %>>Completada</option>
                            </select>
                        </div>
                    </div>
                    <div class="mb-3">
                        <label class="form-label fw-bold">Fecha</label>
                        <input type="date" name="fecha" value="<%= tarea.getFecha() %>" class="form-control">
                    </div>
                </div>
                <div class="card-footer d-flex gap-2">
                    <button type="submit" class="btn btn-primary flex-fill">Guardar Cambios</button>
                    <a href="svListarTareas" class="btn btn-secondary flex-fill">Cancelar</a>
                </div>
            </form>
        </div>
    </div>
</body>
</html>
