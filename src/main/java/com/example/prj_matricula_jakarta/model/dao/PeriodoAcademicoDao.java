package com.example.prj_matricula_jakarta.model.dao;

import com.example.prj_matricula_jakarta.model.entities.PeriodoAcademico;
import java.util.List;

public interface PeriodoAcademicoDao {
    List<PeriodoAcademico> listar();
    PeriodoAcademico buscarPorId(int id);
    void registrar(PeriodoAcademico periodo);
    void actualizar(PeriodoAcademico periodo);
    void eliminar(int id);
}
