<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Detalle de Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<h2 class="mb-4">Detalle de Matrícula</h2>

<!-- Tabla de cursos -->
<table class="table table-striped">
    <thead>
    <tr>
        <th>ID</th>
        <th>Curso</th>
        <th>Estado</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="d" items="${detalles}">
        <tr>
            <td>${d.idDetalle}</td>
            <td>${d.cursoNombre}</td>
            <td>${d.estado}</td>
            <td>
                <a class="btn btn-danger btn-sm"
                   href="detalle?action=retirar&idDetalle=${d.idDetalle}&idMatricula=${idMatricula}">
                    Retirar
                </a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<!-- Formulario para agregar curso dinámico -->
<h4 class="mt-5">Agregar curso</h4>
<form action="detalle" method="post" class="row g-3">
    <input type="hidden" name="idMatricula" value="${idMatricula}">
    <div class="col-auto">
        <label for="idCurso" class="form-label">Curso:</label>
        <select name="idCurso" class="form-select" required>
            <c:forEach var="c" items="${cursos}">
                <option value="${c.idCurso}">${c.nombre}</option>
            </c:forEach>
        </select>
    </div>
    <div class="col-auto align-self-end">
        <button type="submit" class="btn btn-primary">Agregar</button>
    </div>
</form>

<br>
<a href="matriculas?action=lista" class="btn btn-secondary">Volver a Matrículas</a>

</body>
</html>

