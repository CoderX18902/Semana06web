package com.example.prj_matricula_jakarta.model.entities;

public class DetalleMatricula {
    private int idDetalle;
    private int idMatricula;
    private int idCurso;
    private String estado; // matriculado, retirado

    // Campo extra para mostrar el nombre del curso en JSP
    private String cursoNombre;

    public DetalleMatricula() {}

    public DetalleMatricula(int idDetalle, int idMatricula, int idCurso, String estado) {
        this.idDetalle = idDetalle;
        this.idMatricula = idMatricula;
        this.idCurso = idCurso;
        this.estado = estado;
    }

    public int getIdDetalle() { return idDetalle; }
    public void setIdDetalle(int idDetalle) { this.idDetalle = idDetalle; }

    public int getIdMatricula() { return idMatricula; }
    public void setIdMatricula(int idMatricula) { this.idMatricula = idMatricula; }

    public int getIdCurso() { return idCurso; }
    public void setIdCurso(int idCurso) { this.idCurso = idCurso; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCursoNombre() { return cursoNombre; }
    public void setCursoNombre(String cursoNombre) { this.cursoNombre = cursoNombre; }
}


