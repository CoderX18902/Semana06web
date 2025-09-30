<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Lista de Matrículas</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<h2>Lista de Matrículas</h2>

<!-- Contenedor para los botones -->
<div class="d-flex justify-content-between mb-3">
    <a class="btn btn-success" href="matriculas?action=nuevo">Nueva Matrícula</a>
    <a class="btn btn-secondary" href="index.jsp">Regresar</a>
</div>

<table class="table table-bordered">
    <thead>
    <tr>
        <th>ID</th>
        <th>Alumno</th>
        <th>Periodo</th>
        <th>Fecha Matrícula</th>
        <th>Estado</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="m" items="${lista}">
        <tr>
            <td>${m.idMatricula}</td>
            <td>${m.alumnoNombre}</td>
            <td>${m.periodoNombre}</td>
            <td>${m.fechaMatricula}</td>
            <td>${m.estado}</td>
            <td>
                <a class="btn btn-primary btn-sm" href="matriculas?action=editar&id=${m.idMatricula}">Editar</a>
                <a class="btn btn-danger btn-sm" href="matriculas?action=eliminar&id=${m.idMatricula}"
                   onclick="return confirm('¿Está seguro de eliminar esta matrícula?')">Borrar</a>
                <a class="btn btn-info btn-sm" href="detalle?action=listar&idMatricula=${m.idMatricula}">Detalle Cursos</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>


