package com.example.prj_matricula_jakarta.controllers;

import com.example.prj_matricula_jakarta.model.dao.CursoDao;
import com.example.prj_matricula_jakarta.model.dao.impl.CursoDaoImpl;
import com.example.prj_matricula_jakarta.model.entities.Curso;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/cursos")
public class CursoServlet extends HttpServlet {
    private CursoDao dao = new CursoDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action") == null ? "lista" : req.getParameter("action");

        switch (action) {
            case "lista":
                List<Curso> lista = dao.listar();
                req.setAttribute("lista", lista);
                req.getRequestDispatcher("/curso/lista.jsp").forward(req, resp);
                break;

            case "nuevo":
                req.getRequestDispatcher("/curso/registrar.jsp").forward(req, resp);
                break;

            case "editar":
                int idEditar = Integer.parseInt(req.getParameter("id"));
                Curso cursoEditar = dao.buscar(idEditar);
                req.setAttribute("curso", cursoEditar);
                req.getRequestDispatcher("/curso/editar.jsp").forward(req, resp);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(req.getParameter("id"));
                dao.eliminar(idEliminar);
                resp.sendRedirect(req.getContextPath() + "/cursos?action=lista");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");

        if ("guardar".equals(action)) {
            Curso c = new Curso();
            c.setNombre(req.getParameter("nombre"));
            c.setCreditos(Integer.parseInt(req.getParameter("creditos")));
            dao.registrar(c);

        } else if ("actualizar".equals(action)) {
            Curso c = new Curso();
            c.setIdCurso(Integer.parseInt(req.getParameter("idCurso")));
            c.setNombre(req.getParameter("nombre"));
            c.setCreditos(Integer.parseInt(req.getParameter("creditos")));
            dao.actualizar(c);
        }

        resp.sendRedirect(req.getContextPath() + "/cursos?action=lista");
    }
}
