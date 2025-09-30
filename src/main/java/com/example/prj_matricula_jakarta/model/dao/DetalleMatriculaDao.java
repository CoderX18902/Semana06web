package com.example.prj_matricula_jakarta.model.dao;

import com.example.prj_matricula_jakarta.model.entities.DetalleMatricula;
import java.util.List;

public interface DetalleMatriculaDao {
    List<DetalleMatricula> listar();
    void registrar(DetalleMatricula d);
    List<DetalleMatricula> listarPorMatricula(int idMatricula);
    void retirar(int idDetalle);
}

