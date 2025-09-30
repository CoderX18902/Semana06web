<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Sistema de Matrículas</title>
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        .card-hover:hover {
            transform: translateY(-5px);
            transition: all 0.3s ease;
            box-shadow: 0 10px 20px rgba(0,0,0,0.15);
        }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/index.jsp">MatrículaApp</a>
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse"
                data-bs-target="#navbarNav" aria-controls="navbarNav"
                aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav ms-auto">
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/alumnos?action=lista">Alumnos</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/cursos?action=lista">Cursos</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/periodos?action=lista">Periodos</a></li>
                <li class="nav-item"><a class="nav-link" href="${pageContext.request.contextPath}/matriculas?action=lista">Matrículas</a></li>
            </ul>
        </div>
    </div>
</nav>

<div class="container mt-5">
    <div class="text-center mb-5">
        <h1 class="display-4">Bienvenido al Sistema de Matrículas</h1>
        <p class="lead">Gestiona alumnos, cursos, periodos y matrículas de forma sencilla.</p>
    </div>

    <div class="row g-4">
        <!-- Alumnos -->
        <div class="col-sm-6 col-md-3 d-flex">
            <div class="card shadow-sm h-100 card-hover w-100">
                <div class="card-body d-flex flex-column justify-content-between text-center">
                    <div>
                        <h5 class="card-title">Alumnos</h5>
                        <p class="card-text">Registra y administra la información de los estudiantes.</p>
                    </div>
                    <a href="${pageContext.request.contextPath}/alumnos?action=lista" class="btn btn-primary mt-3">Ir</a>
                </div>
            </div>
        </div>

        <!-- Cursos -->
        <div class="col-sm-6 col-md-3 d-flex">
            <div class="card shadow-sm h-100 card-hover w-100">
                <div class="card-body d-flex flex-column justify-content-between text-center">
                    <div>
                        <h5 class="card-title">Cursos</h5>
                        <p class="card-text">Gestiona los cursos disponibles en el sistema.</p>
                    </div>
                    <a href="${pageContext.request.contextPath}/cursos?action=lista" class="btn btn-success mt-3">Ir</a>
                </div>
            </div>
        </div>

        <!-- Periodos -->
        <div class="col-sm-6 col-md-3 d-flex">
            <div class="card shadow-sm h-100 card-hover w-100">
                <div class="card-body d-flex flex-column justify-content-between text-center">
                    <div>
                        <h5 class="card-title">Periodos</h5>
                        <p class="card-text">Controla los periodos académicos vigentes.</p>
                    </div>
                    <a href="${pageContext.request.contextPath}/periodos?action=lista" class="btn btn-warning mt-3">Ir</a>
                </div>
            </div>
        </div>

        <!-- Matrículas -->
        <div class="col-sm-6 col-md-3 d-flex">
            <div class="card shadow-sm h-100 card-hover w-100">
                <div class="card-body d-flex flex-column justify-content-between text-center">
                    <div>
                        <h5 class="card-title">Matrículas</h5>
                        <p class="card-text">Realiza y administra matrículas de alumnos en cursos.</p>
                    </div>
                    <a href="${pageContext.request.contextPath}/matriculas?action=lista" class="btn btn-danger mt-3">Ir</a>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

