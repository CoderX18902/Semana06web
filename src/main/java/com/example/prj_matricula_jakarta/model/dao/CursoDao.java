package com.example.prj_matricula_jakarta.model.dao;

import com.example.prj_matricula_jakarta.model.entities.Curso;
import java.util.List;

public interface CursoDao {
    List<Curso> listar();
    void registrar(Curso c);
    void actualizar(Curso c);
    void eliminar(int idCurso);  // elimina curso y dependencias en DetalleMatricula
    Curso buscar(int idCurso);
}
