<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.mycompany.sistemadetareas.Tarea, java.util.List"%>
<%
    List<Tarea> tareas = (List<Tarea>) request.getAttribute("tareas");
    String mensaje      = (String)  request.getAttribute("mensaje");
    String nombreUsuario= (String)  session.getAttribute("nombreUsuario");
    Integer idUsuario   = (Integer) session.getAttribute("idUsuario");
    String filtro       = (String)  request.getAttribute("filtro");
    String ordenar      = (String)  request.getAttribute("ordenar");
    if (filtro == null) filtro = "Todas";
    if (ordenar == null) ordenar = "";

    Integer totalTodas      = (Integer) request.getAttribute("totalTodas");
    Long totalPendiente     = (Long)    request.getAttribute("totalPendiente");
    Long totalEnProceso     = (Long)    request.getAttribute("totalEnProceso");
    Long totalCompletada    = (Long)    request.getAttribute("totalCompletada");
    if (totalTodas == null) totalTodas = 0;
    if (totalPendiente  == null) totalPendiente  = 0L;
    if (totalEnProceso  == null) totalEnProceso  = 0L;
    if (totalCompletada == null) totalCompletada = 0L;

    if (idUsuario == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Mis Tareas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css">
    <style>
        .prioridad-alta  { background-color: #ffebee; border-left: 4px solid #f44336; }
        .prioridad-media { background-color: #fff3e0; border-left: 4px solid #ff9800; }
        .prioridad-baja  { background-color: #e8f5e9; border-left: 4px solid #4caf50; }
        .card-tarea { transition: all 0.3s; }
        .card-tarea:hover { transform: translateY(-4px); box-shadow: 0 8px 20px rgba(0,0,0,0.15); }
        .nav-filtros .nav-link { border-radius: 30px; padding: 6px 18px; font-weight: 500; color: #495057; }
        .nav-filtros .nav-link.active { background-color: #0d6efd; color: white; }
        .badge-count { font-size: 0.7rem; vertical-align: middle; }
    </style>
</head>
<body class="bg-light">

    <!-- NAVBAR -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary">
        <div class="container">
            <a class="navbar-brand fw-bold" href="svListarTareas">&#128203; Sistema de Tareas</a>
            <div class="navbar-nav ms-auto d-flex flex-row align-items-center gap-3">
                <span class="text-white"><i class="bi bi-person-circle"></i> <strong><%= nombreUsuario %></strong></span>
                <a href="svLogout" class="btn btn-outline-light btn-sm">
                    <i class="bi bi-box-arrow-right"></i> Salir
                </a>
            </div>
        </div>
    </nav>

    <div class="container mt-4">

        <!-- TITULO + BOTON NUEVA TAREA -->
        <div class="d-flex justify-content-between align-items-center mb-3">
            <h2 class="mb-0">Mis Tareas</h2>
            <button class="btn btn-success btn-lg" data-bs-toggle="modal" data-bs-target="#modalAgregar">
                <i class="bi bi-plus-circle"></i> Nueva Tarea
            </button>
        </div>

        <!-- BOTONES DE ACCIONES DE LISTA -->
        <div class="bg-white rounded-3 shadow-sm p-3 mb-3 d-flex flex-wrap gap-2 align-items-center">
            <span class="fw-semibold text-muted me-1"><i class="bi bi-sliders"></i> Acciones:</span>
            <a href="svListarTareas?ordenar=fecha"
               class="btn btn-sm <%= "fecha".equals(ordenar) ? "btn-info text-white" : "btn-outline-info" %>"
               title="Ordena tus tareas de la fecha más próxima a la más lejana">
                <i class="bi bi-sort-up"></i> Ordenar por Fecha
            </a>
            <a href="svAccionesLista?accion=eliminarPrimera"
               class="btn btn-sm btn-outline-warning"
               onclick="return confirm('¿Eliminar la PRIMERA tarea de la lista?')"
               title="Elimina la primera tarea de tu lista">
                <i class="bi bi-skip-start-circle"></i> Eliminar Primera
            </a>
            <a href="svAccionesLista?accion=eliminarUltima"
               class="btn btn-sm btn-outline-danger"
               onclick="return confirm('¿Eliminar la ÚLTIMA tarea de la lista?')"
               title="Elimina la última tarea de tu lista">
                <i class="bi bi-skip-end-circle"></i> Eliminar Última
            </a>
            <% if ("fecha".equals(ordenar)) { %>
            <a href="svListarTareas" class="btn btn-sm btn-outline-secondary ms-auto">
                <i class="bi bi-x-circle"></i> Quitar orden
            </a>
            <% } %>
        </div>

        <!-- MENSAJE -->
        <% if (mensaje != null) { %>
        <div class="alert alert-info alert-dismissible fade show py-2">
            <%= mensaje %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% } %>

        <!-- FILTROS POR ESTADO -->
        <div class="bg-white rounded-3 shadow-sm p-3 mb-4">
            <ul class="nav nav-filtros gap-2 flex-wrap">
                <li class="nav-item">
                    <a class="nav-link <%= "Todas".equals(filtro) ? "active" : "" %>"
                       href="svListarTareas?filtro=Todas">
                        Todas
                        <span class="badge bg-secondary badge-count ms-1"><%= totalTodas %></span>
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link <%= "Pendiente".equals(filtro) ? "active" : "" %>"
                       href="svListarTareas?filtro=Pendiente">
                        <i class="bi bi-clock text-warning"></i> Pendiente
                        <span class="badge bg-warning text-dark badge-count ms-1"><%= totalPendiente %></span>
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link <%= "En Proceso".equals(filtro) ? "active" : "" %>"
                       href="svListarTareas?filtro=En Proceso">
                        <i class="bi bi-arrow-repeat text-primary"></i> En Proceso
                        <span class="badge bg-primary badge-count ms-1"><%= totalEnProceso %></span>
                    </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link <%= "Completada".equals(filtro) ? "active" : "" %>"
                       href="svListarTareas?filtro=Completada">
                        <i class="bi bi-check-circle text-success"></i> Completadas
                        <span class="badge bg-success badge-count ms-1"><%= totalCompletada %></span>
                    </a>
                </li>
            </ul>
        </div>

        <!-- TARJETAS DE TAREAS -->
        <div class="row">
            <% if (tareas != null && !tareas.isEmpty()) {
                for (Tarea t : tareas) {
                    String prioridadClass = t.getPrioridad() == 1 ? "prioridad-alta" :
                                           t.getPrioridad() == 2 ? "prioridad-media" : "prioridad-baja";
                    String badgeColor = t.getPrioridad() == 1 ? "danger" :
                                        t.getPrioridad() == 2 ? "warning text-dark" : "success";
                    String prioridadLabel = t.getPrioridad() == 1 ? "Alta" :
                                            t.getPrioridad() == 2 ? "Media" : "Baja";
                    String estadoIcon = "Completada".equals(t.getEstado())  ? "bi-check-circle-fill text-success" :
                                        "En Proceso".equals(t.getEstado()) ? "bi-arrow-repeat text-primary" :
                                                                              "bi-clock text-warning";
            %>
            <div class="col-md-6 col-lg-4 mb-4">
                <div class="card card-tarea <%= prioridadClass %> h-100">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-start mb-2">
                            <h5 class="card-title mb-0"><%= t.getTitulo() %></h5>
                            <span class="badge bg-<%= badgeColor %> ms-2 flex-shrink-0"><%= prioridadLabel %></span>
                        </div>
                        <p class="card-text text-muted small"><%= t.getDescripcion() %></p>
                        <div class="mt-auto">
                            <small class="d-block"><i class="bi bi-calendar3 me-1"></i><%= t.getFecha() %></small>
                            <small><i class="bi <%= estadoIcon %> me-1"></i>
                                <strong><%= t.getEstado() %></strong>
                            </small>
                        </div>
                    </div>
                    <div class="card-footer bg-white d-flex gap-2">
                        <a href="svEditarForm?id=<%= t.getId() %>" class="btn btn-outline-primary btn-sm flex-fill">
                            <i class="bi bi-pencil"></i> Editar
                        </a>
                        <a href="svEliminarTarea?id=<%= t.getId() %>"
                           class="btn btn-outline-danger btn-sm flex-fill"
                           onclick="return confirm('Eliminar esta tarea?')">
                            <i class="bi bi-trash"></i> Eliminar
                        </a>
                    </div>
                </div>
            </div>
            <% } } else { %>
            <div class="col-12 text-center py-5">
                <i class="bi bi-clipboard-x fs-1 text-muted"></i>
                <h4 class="text-muted mt-3">
                    <% if ("Todas".equals(filtro)) { %>
                        No tienes tareas aun
                    <% } else { %>
                        No hay tareas en estado "<%= filtro %>"
                    <% } %>
                </h4>
                <% if ("Todas".equals(filtro)) { %>
                <p class="text-muted">Crea tu primera tarea con el boton de arriba</p>
                <% } else { %>
                <a href="svListarTareas" class="btn btn-outline-primary mt-2">Ver todas las tareas</a>
                <% } %>
            </div>
            <% } %>
        </div>
    </div>

    <%@ include file="modalAgregar.jsp" %>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
