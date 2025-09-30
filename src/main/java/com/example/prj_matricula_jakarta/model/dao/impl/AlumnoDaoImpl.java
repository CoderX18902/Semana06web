package com.example.prj_matricula_jakarta.model.dao.impl;

import com.example.prj_matricula_jakarta.model.dao.AlumnoDao;
import com.example.prj_matricula_jakarta.model.entities.Alumno;
import com.example.prj_matricula_jakarta.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlumnoDaoImpl implements AlumnoDao {

    @Override
    public List<Alumno> listar() {
        List<Alumno> lista = new ArrayList<>();
        String sql = "SELECT idAlumno, nombres, apellidos, dni, correo FROM Alumno";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Alumno(
                        rs.getInt("idAlumno"),
                        rs.getString("nombres"),
                        rs.getString("apellidos"),
                        rs.getString("dni"),
                        rs.getString("correo")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void registrar(Alumno a) {
        String sql = "INSERT INTO Alumno(nombres, apellidos, dni, correo) VALUES (?,?,?,?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombres());
            ps.setString(2, a.getApellidos());
            ps.setString(3, a.getDni());
            ps.setString(4, a.getCorreo());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Alumno obtenerPorId(int id) {
        String sql = "SELECT idAlumno, nombres, apellidos, dni, correo FROM Alumno WHERE idAlumno=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Alumno(
                            rs.getInt("idAlumno"),
                            rs.getString("nombres"),
                            rs.getString("apellidos"),
                            rs.getString("dni"),
                            rs.getString("correo")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void actualizar(Alumno a) {
        String sql = "UPDATE Alumno SET nombres=?, apellidos=?, dni=?, correo=? WHERE idAlumno=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getNombres());
            ps.setString(2, a.getApellidos());
            ps.setString(3, a.getDni());
            ps.setString(4, a.getCorreo());
            ps.setInt(5, a.getIdAlumno());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM Alumno WHERE idAlumno=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
