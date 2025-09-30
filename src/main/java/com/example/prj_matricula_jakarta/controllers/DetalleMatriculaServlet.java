package com.example.prj_matricula_jakarta.controllers;

import com.example.prj_matricula_jakarta.model.dao.*;
import com.example.prj_matricula_jakarta.model.dao.impl.*;
import com.example.prj_matricula_jakarta.model.entities.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/detalle")
public class DetalleMatriculaServlet extends HttpServlet {

    private final DetalleMatriculaDao detalleDao = new DetalleMatriculaDaoImpl();
    private final CursoDao cursoDao = new CursoDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) action = "listar";

        try {
            int idMatricula = Integer.parseInt(req.getParameter("idMatricula"));

            switch (action) {
                case "listar":
                    List<DetalleMatricula> detalles = detalleDao.listarPorMatricula(idMatricula);
                    List<Curso> cursos = cursoDao.listar(); // para el select dinámico
                    req.setAttribute("detalles", detalles);
                    req.setAttribute("cursos", cursos);
                    req.setAttribute("idMatricula", idMatricula);
                    req.getRequestDispatcher("/matricula/detalle.jsp").forward(req, resp);
                    break;

                case "retirar":
                    int idDetalle = Integer.parseInt(req.getParameter("idDetalle"));
                    detalleDao.retirar(idDetalle);
                    resp.sendRedirect(req.getContextPath() + "/detalle?action=listar&idMatricula=" + idMatricula);
                    break;

                default:
                    resp.sendRedirect(req.getContextPath() + "/matriculas?action=lista");
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Error al procesar detalle de matrícula", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int idMatricula = Integer.parseInt(req.getParameter("idMatricula"));
            int idCurso = Integer.parseInt(req.getParameter("idCurso"));

            DetalleMatricula detalle = new DetalleMatricula();
            detalle.setIdMatricula(idMatricula);
            detalle.setIdCurso(idCurso);
            detalle.setEstado("matriculado");

            detalleDao.registrar(detalle);

            resp.sendRedirect(req.getContextPath() + "/detalle?action=listar&idMatricula=" + idMatricula);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Error al registrar detalle de matrícula", e);
        }
    }
}

