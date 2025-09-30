package com.example.prj_matricula_jakarta.model.dao;

import com.example.prj_matricula_jakarta.model.entities.Alumno;
import java.util.List;

public interface AlumnoDao {
    List<Alumno> listar();
    void registrar(Alumno a);
    Alumno obtenerPorId(int id);
    void actualizar(Alumno a);
    void eliminar(int id);
}
