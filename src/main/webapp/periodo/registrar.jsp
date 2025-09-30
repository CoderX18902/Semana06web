<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Registrar Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex justify-content-center align-items-center vh-100">

<div class="card p-4 shadow" style="min-width: 400px;">
    <h3 class="mb-3 text-center">Registrar Matrícula</h3>

    <form action="${pageContext.request.contextPath}/matriculas" method="post">
        <!-- Acción POST que el Servlet entiende -->
        <input type="hidden" name="action" value="registrar">

        <div class="mb-3">
            <label for="idAlumno" class="form-label">Alumno</label>
            <select id="idAlumno" name="idAlumno" class="form-select" required>
                <option value="">-- Seleccione un Alumno --</option>
                <c:forEach var="alumno" items="${listaAlumnos}">
                    <option value="${alumno.idAlumno}">${alumno.nombre}</option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label for="idPeriodo" class="form-label">Periodo Académico</label>
            <select id="idPeriodo" name="idPeriodo" class="form-select" required>
                <option value="">-- Seleccione un Periodo --</option>
                <c:forEach var="periodo" items="${listaPeriodos}">
                    <option value="${periodo.idPeriodo}">${periodo.nombrePeriodo}</option>
                </c:forEach>
            </select>
        </div>

        <div class="mb-3">
            <label for="estado" class="form-label">Estado</label>
            <select id="estado" name="estado" class="form-select" required>
                <option value="activo" selected>Activo</option>
                <option value="inactivo">Inactivo</option>
            </select>
        </div>

        <div class="d-flex justify-content-between">
            <button type="submit" class="btn btn-success">Guardar</button>
            <a href="${pageContext.request.contextPath}/matriculas?action=lista" class="btn btn-secondary">Regresar</a>
        </div>
    </form>
</div>

</body>
</html>


