<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Sistema de Tareas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: linear-gradient(135deg, #667eea 0%, #764ba2 100%); min-height: 100vh; }
        .card-auth { border-radius: 16px; box-shadow: 0 12px 35px rgba(0,0,0,0.25); }
        .nav-pills .nav-link { color: #6c757d; font-weight: 500; }
        .nav-pills .nav-link.active { background-color: #0d6efd; color: white; }
    </style>
</head>
<body class="d-flex align-items-center py-5">
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-5">
                <div class="text-center mb-4">
                    <span style="font-size:3rem;">&#128203;</span>
                    <h2 class="fw-bold text-white mt-2">Sistema de Tareas</h2>
                </div>

                <div class="card card-auth p-4">
                    <!-- Pestanas Login / Registrar -->
                    <ul class="nav nav-pills nav-fill mb-4" id="authTab">
                        <li class="nav-item">
                            <a class="nav-link <%= request.getAttribute("errorRegistro") != null ? "" : "active" %>"
                               id="tab-login" href="#" onclick="mostrar('login')">Iniciar Sesion</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link <%= request.getAttribute("errorRegistro") != null ? "active" : "" %>"
                               id="tab-registro" href="#" onclick="mostrar('registro')">Crear Cuenta</a>
                        </li>
                    </ul>

                    <!-- Mensajes globales -->
                    <% if (request.getAttribute("mensaje") != null) { %>
                    <div class="alert alert-success text-center py-2">
                        <%= request.getAttribute("mensaje") %>
                    </div>
                    <% } %>

                    <!-- FORMULARIO LOGIN -->
                    <div id="panel-login" style="<%= request.getAttribute("errorRegistro") != null ? "display:none" : "" %>">
                        <% if (request.getAttribute("mensaje") == null && request.getAttribute("errorLogin") != null) { %>
                        <div class="alert alert-danger text-center py-2"><%= request.getAttribute("errorLogin") %></div>
                        <% } %>
                        <% if (request.getAttribute("mensaje") == null && request.getAttribute("mensaje") == null
                              && request.getAttribute("errorRegistro") == null
                              && request.getAttribute("errorLogin") == null
                              && request.getAttribute("mensaje") != null) { %>
                        <% } %>
                        <%-- mensaje de login incorrecto viene como "mensaje" en svLogin --%>
                        <% String msgLogin = (String) request.getAttribute("mensaje");
                           if (msgLogin != null && msgLogin.contains("ID o contrasena")) { %>
                        <div class="alert alert-danger text-center py-2"><%= msgLogin %></div>
                        <% } %>
                        <form action="svLogin" method="POST">
                            <div class="mb-3">
                                <label class="form-label fw-semibold">ID de Usuario</label>
                                <input type="number" name="id" class="form-control form-control-lg" required
                                       placeholder="Ej: 1">
                            </div>
                            <div class="mb-4">
                                <label class="form-label fw-semibold">Contrasena</label>
                                <input type="password" name="password" class="form-control form-control-lg" required>
                            </div>
                            <button type="submit" class="btn btn-primary btn-lg w-100">Iniciar Sesion</button>
                        </form>
                        <hr>
                        <p class="text-muted text-center small mb-0">
                            Usuarios de prueba: ID 1 / admin123 &nbsp;|&nbsp; ID 2 / juan123
                        </p>
                    </div>

                    <!-- FORMULARIO REGISTRO -->
                    <div id="panel-registro" style="<%= request.getAttribute("errorRegistro") != null ? "" : "display:none" %>">
                        <% if (request.getAttribute("errorRegistro") != null) { %>
                        <div class="alert alert-danger text-center py-2"><%= request.getAttribute("errorRegistro") %></div>
                        <% } %>
                        <form action="svRegistrarUsuario" method="POST">
                            <div class="mb-3">
                                <label class="form-label fw-semibold">ID de Usuario <span class="text-muted small">(numero unico)</span></label>
                                <input type="number" name="newId" class="form-control" required min="1" placeholder="Ej: 10">
                            </div>
                            <div class="mb-3">
                                <label class="form-label fw-semibold">Nombre</label>
                                <input type="text" name="newNombre" class="form-control" required placeholder="Tu nombre">
                            </div>
                            <div class="mb-3">
                                <label class="form-label fw-semibold">Contrasena</label>
                                <input type="password" name="newPassword" class="form-control" required>
                            </div>
                            <div class="mb-4">
                                <label class="form-label fw-semibold">Confirmar Contrasena</label>
                                <input type="password" name="confirmarPassword" class="form-control" required>
                            </div>
                            <button type="submit" class="btn btn-success btn-lg w-100">Crear Cuenta</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <script>
        function mostrar(panel) {
            document.getElementById('panel-login').style.display    = panel === 'login'    ? '' : 'none';
            document.getElementById('panel-registro').style.display = panel === 'registro' ? '' : 'none';
            document.getElementById('tab-login').classList.toggle('active',    panel === 'login');
            document.getElementById('tab-registro').classList.toggle('active', panel === 'registro');
        }
    </script>
</body>
</html>
