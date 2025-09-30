<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Editar Alumno</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center min-vh-100">
    <div class="card p-4 shadow rounded" style="max-width: 500px; width: 100%;">
        <h2 class="mb-4 text-center">Editar Alumno</h2>
        <form method="post" action="${pageContext.request.contextPath}/alumnos?action=actualizar">
            <input type="hidden" name="idAlumno" value="${alumno.idAlumno}">

            <div class="mb-3">
                <label class="form-label">Nombres</label>
                <input type="text" name="nombres" value="${alumno.nombres}" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Apellidos</label>
                <input type="text" name="apellidos" value="${alumno.apellidos}" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">DNI</label>
                <input type="text" name="dni" value="${alumno.dni}" class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Correo</label>
                <input type="email" name="correo" value="${alumno.correo}" class="form-control" required>
            </div>

            <div class="d-flex justify-content-between">
                <button type="submit" class="btn btn-primary">Actualizar</button>
                <a href="${pageContext.request.contextPath}/alumnos?action=lista" class="btn btn-secondary">Regresar</a>
            </div>
        </form>
    </div>
</div>

</body>
</html>
