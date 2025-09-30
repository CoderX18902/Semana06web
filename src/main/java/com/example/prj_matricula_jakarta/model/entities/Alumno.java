package com.example.prj_matricula_jakarta.model.entities;

public class Alumno {
    private int idAlumno;
    private String nombres;
    private String apellidos;
    private String dni;
    private String correo;

    // Constructor vacío
    public Alumno() {}

    // Constructor completo
    public Alumno(int idAlumno, String nombres, String apellidos, String dni, String correo) {
        this.idAlumno = idAlumno;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.dni = dni;
        this.correo = correo;
    }

    // Getters y Setters
    public int getIdAlumno() { return idAlumno; }
    public void setIdAlumno(int idAlumno) { this.idAlumno = idAlumno; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}
