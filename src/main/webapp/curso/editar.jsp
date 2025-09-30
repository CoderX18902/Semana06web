<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Editar Curso</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container d-flex justify-content-center align-items-center min-vh-100">
    <div class="card p-4 shadow rounded" style="max-width: 500px; width: 100%;">
        <h2 class="mb-4 text-center">Editar Curso</h2>
        <form method="post" action="${pageContext.request.contextPath}/cursos?action=actualizar">

            <input type="hidden" name="idCurso" value="${curso.idCurso}">

            <div class="mb-3">
                <label class="form-label">Nombre</label>
                <input type="text" name="nombre" class="form-control" value="${curso.nombre}" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Créditos</label>
                <input type="number" name="creditos" class="form-control" value="${curso.creditos}" min="1" required>
            </div>

            <div class="d-flex justify-content-between">
                <button type="submit" class="btn btn-primary">Actualizar</button>
                <a href="${pageContext.request.contextPath}/cursos?action=lista" class="btn btn-secondary">Regresar</a>
            </div>

        </form>
    </div>
</div>

</body>
</html>
