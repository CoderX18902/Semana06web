package com.example.prj_matricula_jakarta.controllers;

import com.example.prj_matricula_jakarta.model.dao.AlumnoDao;
import com.example.prj_matricula_jakarta.model.dao.impl.AlumnoDaoImpl;
import com.example.prj_matricula_jakarta.model.entities.Alumno;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/alumnos")
public class AlumnoServlet extends HttpServlet {
    private AlumnoDao dao = new AlumnoDaoImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action") == null ? "lista" : req.getParameter("action");

        switch (action) {
            case "lista":
                List<Alumno> lista = dao.listar();
                req.setAttribute("lista", lista);
                req.getRequestDispatcher("/alumno/lista.jsp").forward(req, resp);
                break;

            case "nuevo":
                req.getRequestDispatcher("/alumno/registrar.jsp").forward(req, resp);
                break;

            case "editar":
                int idEditar = Integer.parseInt(req.getParameter("id"));
                Alumno alumnoEditar = dao.obtenerPorId(idEditar);
                req.setAttribute("alumno", alumnoEditar);
                req.getRequestDispatcher("/alumno/editar.jsp").forward(req, resp);
                break;

            case "eliminar":
                int idEliminar = Integer.parseInt(req.getParameter("id"));
                dao.eliminar(idEliminar);
                resp.sendRedirect(req.getContextPath() + "/alumnos?action=lista");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String action = req.getParameter("action");

        if ("guardar".equals(action)) {
            Alumno a = new Alumno();
            a.setNombres(req.getParameter("nombres"));
            a.setApellidos(req.getParameter("apellidos"));
            a.setDni(req.getParameter("dni"));
            a.setCorreo(req.getParameter("correo"));

            dao.registrar(a);
        } else if ("actualizar".equals(action)) {
            Alumno a = new Alumno();
            a.setIdAlumno(Integer.parseInt(req.getParameter("idAlumno")));
            a.setNombres(req.getParameter("nombres"));
            a.setApellidos(req.getParameter("apellidos"));
            a.setDni(req.getParameter("dni"));
            a.setCorreo(req.getParameter("correo"));

            dao.actualizar(a);
        }

        resp.sendRedirect(req.getContextPath() + "/alumnos?action=lista");
    }
}
