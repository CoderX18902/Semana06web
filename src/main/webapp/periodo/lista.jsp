<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Lista de Periodos Académicos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container my-5">

<h2 class="mb-4">Lista de Periodos Académicos</h2>

<div class="mb-3 d-flex justify-content-between">
    <!-- Botón Regresar al index.jsp -->
    <a href="${pageContext.request.contextPath}/index.jsp" class="btn btn-secondary">Regresar</a>

    <!-- Botón Nuevo Periodo -->
    <a href="${pageContext.request.contextPath}/periodos?action=registrar" class="btn btn-success">Nuevo Periodo</a>
</div>

<table class="table table-striped">
    <thead class="table-dark">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Fecha Inicio</th>
        <th>Fecha Fin</th>
        <th>Estado</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="p" items="${lista}">
        <tr>
            <td>${p.idPeriodo}</td>
            <td>${p.nombrePeriodo}</td>
            <td>${p.fechaInicio}</td>
            <td>${p.fechaFin}</td>
            <td>${p.estado}</td>
            <td>
                <a href="${pageContext.request.contextPath}/periodos?action=editar&id=${p.idPeriodo}" class="btn btn-warning btn-sm">Editar</a>
                <a href="${pageContext.request.contextPath}/periodos?action=eliminar&id=${p.idPeriodo}" class="btn btn-danger btn-sm" onclick="return confirm('¿Desea eliminar este periodo?');">Eliminar</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

</body>
</html>



