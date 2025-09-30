package com.example.prj_matricula_jakarta.controllers;

import com.example.prj_matricula_jakarta.model.dao.MatriculaDao;
import com.example.prj_matricula_jakarta.model.dao.impl.MatriculaDaoImpl;
import com.example.prj_matricula_jakarta.model.entities.Matricula;
import com.example.prj_matricula_jakarta.model.dao.AlumnoDao;
import com.example.prj_matricula_jakarta.model.dao.impl.AlumnoDaoImpl;
import com.example.prj_matricula_jakarta.model.dao.PeriodoAcademicoDao;
import com.example.prj_matricula_jakarta.model.dao.impl.PeriodoAcademicoDaoImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/matriculas")
public class MatriculaServlet extends HttpServlet {

    private final MatriculaDao dao = new MatriculaDaoImpl();
    private final AlumnoDao alumnoDao = new AlumnoDaoImpl();
    private final PeriodoAcademicoDao periodoDao = new PeriodoAcademicoDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "lista";

        switch (action) {
            case "lista":
                List<Matricula> lista = dao.listar();
                req.setAttribute("lista", lista);
                req.getRequestDispatcher("/matricula/lista.jsp").forward(req, resp);
                break;

            case "nuevo":
                req.setAttribute("alumnos", alumnoDao.listar());
                req.setAttribute("periodos", periodoDao.listar());
                req.getRequestDispatcher("/matricula/registrar.jsp").forward(req, resp);
                break;

            case "editar":
                int id = Integer.parseInt(req.getParameter("id"));
                Matricula m = dao.buscar(id);
                req.setAttribute("matricula", m);
                req.setAttribute("alumnos", alumnoDao.listar());
                req.setAttribute("periodos", periodoDao.listar());
                req.getRequestDispatcher("/matricula/editar.jsp").forward(req, resp);
                break;

            case "eliminar":
                dao.eliminar(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect(req.getContextPath() + "/matriculas?action=lista");
                break;

            default:
                resp.sendRedirect(req.getContextPath() + "/matriculas?action=lista");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        String action = req.getParameter("action");

        int idAlumno = Integer.parseInt(req.getParameter("idAlumno"));
        int idPeriodo = Integer.parseInt(req.getParameter("idPeriodo"));
        String estado = req.getParameter("estado");

        Matricula m = new Matricula();
        m.setIdAlumno(idAlumno);
        m.setIdPeriodo(idPeriodo);
        m.setEstado(estado);

        if ("registrar".equals(action)) {
            m.setFechaMatricula(LocalDate.now());
            dao.registrar(m);
        } else if ("actualizar".equals(action)) {
            int idMatricula = Integer.parseInt(req.getParameter("idMatricula"));
            m.setIdMatricula(idMatricula);
            dao.actualizar(m);
        }

        resp.sendRedirect(req.getContextPath() + "/matriculas?action=lista");
    }
}
