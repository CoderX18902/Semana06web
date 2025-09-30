package com.example.prj_matricula_jakarta.model.dao.impl;

import com.example.prj_matricula_jakarta.model.dao.MatriculaDao;
import com.example.prj_matricula_jakarta.model.entities.Matricula;
import com.example.prj_matricula_jakarta.util.DBConn;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MatriculaDaoImpl implements MatriculaDao {

    @Override
    public List<Matricula> listar() {
        List<Matricula> lista = new ArrayList<>();
        String sql = "SELECT m.*, a.nombres AS alumnoNombre, p.nombrePeriodo AS periodoNombre " +
                "FROM matricula m " +
                "LEFT JOIN alumno a ON m.idAlumno = a.idAlumno " +
                "LEFT JOIN periodoacademico p ON m.idPeriodo = p.idPeriodo";

        try (Connection conn = DBConn.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Matricula m = new Matricula();
                m.setIdMatricula(rs.getInt("idMatricula"));
                m.setIdAlumno(rs.getInt("idAlumno"));
                m.setIdPeriodo(rs.getInt("idPeriodo"));

                Timestamp ts = rs.getTimestamp("fechaMatricula");
                if (ts != null) {
                    m.setFechaMatricula(ts.toLocalDateTime().toLocalDate());
                }

                m.setEstado(rs.getString("estado"));
                m.setAlumnoNombre(rs.getString("alumnoNombre"));
                m.setPeriodoNombre(rs.getString("periodoNombre"));

                lista.add(m);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al listar matrículas", e);
        }
        return lista;
    }

    @Override
    public void registrar(Matricula m) {
        String sql = "INSERT INTO matricula (idAlumno, idPeriodo, fechaMatricula, estado) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, m.getIdAlumno());
            ps.setInt(2, m.getIdPeriodo());
            ps.setDate(3, Date.valueOf(m.getFechaMatricula()));
            ps.setString(4, m.getEstado());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al registrar matrícula", e);
        }
    }

    @Override
    public void actualizar(Matricula m) {
        String sql = "UPDATE matricula SET idAlumno=?, idPeriodo=?, estado=? WHERE idMatricula=?";
        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, m.getIdAlumno());
            ps.setInt(2, m.getIdPeriodo());
            ps.setString(3, m.getEstado());
            ps.setInt(4, m.getIdMatricula());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al actualizar matrícula", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM matricula WHERE idMatricula=?";
        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al eliminar matrícula", e);
        }
    }

    @Override
    public Matricula buscar(int id) {
        Matricula m = null;
        String sql = "SELECT m.*, a.nombres AS alumnoNombre, p.nombrePeriodo AS periodoNombre " +
                "FROM matricula m " +
                "LEFT JOIN alumno a ON m.idAlumno = a.idAlumno " +
                "LEFT JOIN periodoacademico p ON m.idPeriodo = p.idPeriodo " +
                "WHERE m.idMatricula=?";

        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                m = new Matricula();
                m.setIdMatricula(rs.getInt("idMatricula"));
                m.setIdAlumno(rs.getInt("idAlumno"));
                m.setIdPeriodo(rs.getInt("idPeriodo"));

                Timestamp ts = rs.getTimestamp("fechaMatricula");
                if (ts != null) {
                    m.setFechaMatricula(ts.toLocalDateTime().toLocalDate());
                }

                m.setEstado(rs.getString("estado"));
                m.setAlumnoNombre(rs.getString("alumnoNombre"));
                m.setPeriodoNombre(rs.getString("periodoNombre"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al buscar matrícula", e);
        }
        return m;
    }
}
