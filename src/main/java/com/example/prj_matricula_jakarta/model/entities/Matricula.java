package com.example.prj_matricula_jakarta.model.entities;

import java.time.LocalDate;

public class Matricula {
    private int idMatricula;
    private int idAlumno;
    private int idPeriodo;
    private LocalDate fechaMatricula;
    private String estado; // activo, retirado

    // Campos para mostrar en JSP
    private String alumnoNombre;
    private String periodoNombre;

    public Matricula() {}

    public Matricula(int idMatricula, int idAlumno, int idPeriodo, LocalDate fechaMatricula, String estado) {
        this.idMatricula = idMatricula;
        this.idAlumno = idAlumno;
        this.idPeriodo = idPeriodo;
        this.fechaMatricula = fechaMatricula;
        this.estado = estado;
    }

    // Getters y Setters
    public int getIdMatricula() { return idMatricula; }
    public void setIdMatricula(int idMatricula) { this.idMatricula = idMatricula; }

    public int getIdAlumno() { return idAlumno; }
    public void setIdAlumno(int idAlumno) { this.idAlumno = idAlumno; }

    public int getIdPeriodo() { return idPeriodo; }
    public void setIdPeriodo(int idPeriodo) { this.idPeriodo = idPeriodo; }

    public LocalDate getFechaMatricula() { return fechaMatricula; }
    public void setFechaMatricula(LocalDate fechaMatricula) { this.fechaMatricula = fechaMatricula; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getAlumnoNombre() { return alumnoNombre; }
    public void setAlumnoNombre(String alumnoNombre) { this.alumnoNombre = alumnoNombre; }

    public String getPeriodoNombre() { return periodoNombre; }
    public void setPeriodoNombre(String periodoNombre) { this.periodoNombre = periodoNombre; }
}
