<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Editar Matrícula</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="container mt-5">

<h2 class="text-center mb-4">Editar Matrícula</h2>

<!-- Contenedor centrado -->
<div class="d-flex justify-content-center">
    <div class="card w-50">
        <div class="card-body">
            <form action="matriculas" method="post">
                <input type="hidden" name="action" value="actualizar">
                <input type="hidden" name="idMatricula" value="${matricula.idMatricula}">

                <div class="mb-3">
                    <label>Alumno:</label>
                    <select name="idAlumno" class="form-control">
                        <c:forEach var="a" items="${alumnos}">
                            <option value="${a.idAlumno}" ${a.idAlumno == matricula.idAlumno ? 'selected' : ''}>${a.nombres}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
                    <label>Periodo:</label>
                    <select name="idPeriodo" class="form-control">
                        <c:forEach var="p" items="${periodos}">
                            <option value="${p.idPeriodo}" ${p.idPeriodo == matricula.idPeriodo ? 'selected' : ''}>${p.nombrePeriodo}</option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
                    <label>Estado:</label>
                    <select name="estado" class="form-control">
                        <option value="activo" ${matricula.estado == 'activo' ? 'selected' : ''}>Activo</option>
                        <option value="retirado" ${matricula.estado == 'retirado' ? 'selected' : ''}>Retirado</option>
                    </select>
                </div>

                <div class="d-flex justify-content-between">
                    <button type="submit" class="btn btn-primary">Actualizar</button>
                    <a href="matriculas?action=lista" class="btn btn-secondary">Cancelar</a>
                </div>
            </form>
        </div>
    </div>
</div>

</body>
</html>




