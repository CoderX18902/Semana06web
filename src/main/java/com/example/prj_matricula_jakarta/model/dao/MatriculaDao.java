package com.example.prj_matricula_jakarta.model.dao;

import com.example.prj_matricula_jakarta.model.entities.Matricula;
import java.util.List;

public interface MatriculaDao {
    List<Matricula> listar();
    void registrar(Matricula m);
    void actualizar(Matricula m);
    Matricula buscar(int id);
    void eliminar(int id);
}
