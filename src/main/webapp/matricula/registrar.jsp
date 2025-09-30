<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Registrar Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<div class="container mt-5 d-flex justify-content-center">
    <div class="card p-4 shadow" style="width: 450px;">
        <h4 class="card-title mb-4 text-center">Registrar Matrícula</h4>

        <form action="matriculas" method="post">
            <input type="hidden" name="action" value="registrar">

            <!-- Alumno -->
            <div class="mb-3">
                <label for="idAlumno" class="form-label">Alumno:</label>
                <select name="idAlumno" class="form-select" required>
                    <c:forEach var="a" items="${alumnos}">
                        <option value="${a.idAlumno}">${a.nombres} ${a.apellidos}</option>
                    </c:forEach>
                </select>
            </div>

            <!-- Periodo -->
            <div class="mb-3">
                <label for="idPeriodo" class="form-label">Periodo:</label>
                <select name="idPeriodo" class="form-select" required>
                    <c:forEach var="p" items="${periodos}">
                        <option value="${p.idPeriodo}">${p.nombrePeriodo} (${p.fechaInicio} - ${p.fechaFin})</option>
                    </c:forEach>
                </select>
            </div>

            <!-- Estado -->
            <div class="mb-3">
                <label for="estado" class="form-label">Estado:</label>
                <select name="estado" class="form-select" required>
                    <option value="activo">Activo</option>
                    <option value="retirado">Retirado</option>
                </select>
            </div>

            <!-- Botones -->
            <div class="d-flex justify-content-between">
                <button type="submit" class="btn btn-success">Guardar</button>
                <a href="matriculas?action=lista" class="btn btn-secondary">Regresar</a>
            </div>
        </form>
    </div>
</div>

</body>
</html>


