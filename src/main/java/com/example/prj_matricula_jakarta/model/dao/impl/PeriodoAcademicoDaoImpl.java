package com.example.prj_matricula_jakarta.model.dao.impl;

import com.example.prj_matricula_jakarta.model.dao.PeriodoAcademicoDao;
import com.example.prj_matricula_jakarta.model.entities.PeriodoAcademico;
import com.example.prj_matricula_jakarta.util.DBConn;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PeriodoAcademicoDaoImpl implements PeriodoAcademicoDao {

    @Override
    public List<PeriodoAcademico> listar() {
        List<PeriodoAcademico> lista = new ArrayList<>();
        String sql = "SELECT idPeriodo, nombrePeriodo, fechaInicio, fechaFin, estado FROM periodoacademico";

        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PeriodoAcademico p = new PeriodoAcademico(
                        rs.getInt("idPeriodo"),
                        rs.getString("nombrePeriodo"),
                        rs.getDate("fechaInicio").toLocalDate(),
                        rs.getDate("fechaFin").toLocalDate(),
                        rs.getString("estado")
                );
                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public PeriodoAcademico buscarPorId(int id) {
        String sql = "SELECT idPeriodo, nombrePeriodo, fechaInicio, fechaFin, estado FROM periodoacademico WHERE idPeriodo=?";
        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new PeriodoAcademico(
                            rs.getInt("idPeriodo"),
                            rs.getString("nombrePeriodo"),
                            rs.getDate("fechaInicio").toLocalDate(),
                            rs.getDate("fechaFin").toLocalDate(),
                            rs.getString("estado")
                    );
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void registrar(PeriodoAcademico periodo) {
        String sql = "INSERT INTO periodoacademico (nombrePeriodo, fechaInicio, fechaFin, estado) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, periodo.getNombrePeriodo());
            ps.setDate(2, Date.valueOf(periodo.getFechaInicio()));
            ps.setDate(3, Date.valueOf(periodo.getFechaFin()));
            ps.setString(4, periodo.getEstado());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actualizar(PeriodoAcademico periodo) {
        String sql = "UPDATE periodoacademico SET nombrePeriodo=?, fechaInicio=?, fechaFin=?, estado=? WHERE idPeriodo=?";
        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, periodo.getNombrePeriodo());
            ps.setDate(2, Date.valueOf(periodo.getFechaInicio()));
            ps.setDate(3, Date.valueOf(periodo.getFechaFin()));
            ps.setString(4, periodo.getEstado());
            ps.setInt(5, periodo.getIdPeriodo());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM periodoacademico WHERE idPeriodo=?";
        try (Connection conn = DBConn.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

