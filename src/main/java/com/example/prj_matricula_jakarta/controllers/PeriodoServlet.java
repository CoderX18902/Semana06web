package com.example.prj_matricula_jakarta.controllers;

import com.example.prj_matricula_jakarta.model.dao.PeriodoAcademicoDao;
import com.example.prj_matricula_jakarta.model.dao.impl.PeriodoAcademicoDaoImpl;
import com.example.prj_matricula_jakarta.model.entities.PeriodoAcademico;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@WebServlet("/periodos")
public class PeriodoServlet extends HttpServlet {

    private PeriodoAcademicoDao dao = new PeriodoAcademicoDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        if (action == null) action = "lista";

        switch (action) {
            case "registrar":
                req.getRequestDispatcher("/periodo/registrar.jsp").forward(req, resp);
                break;
            case "editar":
                editar(req, resp);
                break;
            case "eliminar":
                eliminar(req, resp);
                break;
            default: // lista
                listar(req, resp);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException, ServletException {

        String action = req.getParameter("action");
        if (action == null) action = "registrar";

        switch (action) {
            case "registrar":
                registrar(req, resp);
                break;
            case "actualizar":
                actualizar(req, resp);
                break;
        }
    }

    private void listar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<PeriodoAcademico> lista = dao.listar();
        req.setAttribute("lista", lista);
        req.getRequestDispatcher("/periodo/lista.jsp").forward(req, resp);
    }

    private void registrar(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        String nombre = req.getParameter("nombrePeriodo");
        LocalDate inicio = LocalDate.parse(req.getParameter("fechaInicio"));
        LocalDate fin = LocalDate.parse(req.getParameter("fechaFin"));
        String estado = req.getParameter("estado");

        PeriodoAcademico p = new PeriodoAcademico(0, nombre, inicio, fin, estado);
        dao.registrar(p);

        resp.sendRedirect(req.getContextPath() + "/periodos?action=lista");
    }

    private void editar(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        PeriodoAcademico p = dao.buscarPorId(id);
        req.setAttribute("periodo", p);
        req.getRequestDispatcher("/periodo/editar.jsp").forward(req, resp);
    }

    private void actualizar(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        int id = Integer.parseInt(req.getParameter("idPeriodo"));
        String nombre = req.getParameter("nombrePeriodo");
        LocalDate inicio = LocalDate.parse(req.getParameter("fechaInicio"));
        LocalDate fin = LocalDate.parse(req.getParameter("fechaFin"));
        String estado = req.getParameter("estado");

        PeriodoAcademico p = new PeriodoAcademico(id, nombre, inicio, fin, estado);
        dao.actualizar(p);

        resp.sendRedirect(req.getContextPath() + "/periodos?action=lista");
    }

    private void eliminar(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {
        int id = Integer.parseInt(req.getParameter("id"));
        dao.eliminar(id);
        resp.sendRedirect(req.getContextPath() + "/periodos?action=lista");
    }
}
