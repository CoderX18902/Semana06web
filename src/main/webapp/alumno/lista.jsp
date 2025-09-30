<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Lista de Alumnos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container my-5">

<div class="d-flex justify-content-between align-items-center mb-4">
    <h2 class="fw-bold">Lista de Alumnos</h2>
    <div>
        <a href="${pageContext.request.contextPath}/" class="btn btn-outline-secondary me-2">Regresar</a>
        <a href="${pageContext.request.contextPath}/alumnos?action=nuevo" class="btn btn-success">Nuevo Alumno</a>
    </div>
</div>

<table class="table table-striped table-bordered table-hover shadow-sm">
    <thead class="table-dark text-center">
    <tr>
        <th>ID</th>
        <th>Nombres</th>
        <th>Apellidos</th>
        <th>DNI</th>
        <th>Correo</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="a" items="${lista}">
        <tr class="align-middle text-center">
            <td>${a.idAlumno}</td>
            <td>${a.nombres}</td>
            <td>${a.apellidos}</td>
            <td>${a.dni}</td>
            <td>${a.correo}</td>
            <td>
                <a href="${pageContext.request.contextPath}/alumnos?action=editar&id=${a.idAlumno}" class="btn btn-warning btn-sm me-1">Editar</a>
                <a href="${pageContext.request.contextPath}/alumnos?action=eliminar&id=${a.idAlumno}"
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('¿Seguro que desea eliminar este alumno?')">Eliminar</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>
