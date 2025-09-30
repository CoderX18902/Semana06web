package com.example.prj_matricula_jakarta.model.dao.impl;

import com.example.prj_matricula_jakarta.model.dao.DetalleMatriculaDao;
import com.example.prj_matricula_jakarta.model.entities.DetalleMatricula;
import com.example.prj_matricula_jakarta.util.DBConn;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetalleMatriculaDaoImpl implements DetalleMatriculaDao {

    @Override
    public List<DetalleMatricula> listar() {
        List<DetalleMatricula> lista = new ArrayList<>();
        String sql = "SELECT d.*, c.nombre AS cursoNombre FROM detallematricula d " +
                "JOIN curso c ON d.idCurso = c.idCurso";

        try (Connection cn = DBConn.getConnection();
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                DetalleMatricula d = new DetalleMatricula();
                d.setIdDetalle(rs.getInt("idDetalle"));
                d.setIdMatricula(rs.getInt("idMatricula"));
                d.setIdCurso(rs.getInt("idCurso"));
                d.setEstado(rs.getString("estado"));
                d.setCursoNombre(rs.getString("cursoNombre"));
                lista.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al listar detalles de matrícula", e);
        }

        return lista;
    }

    @Override
    public List<DetalleMatricula> listarPorMatricula(int idMatricula) {
        List<DetalleMatricula> lista = new ArrayList<>();
        String sql = "SELECT d.*, c.nombre AS cursoNombre FROM detallematricula d " +
                "JOIN curso c ON d.idCurso = c.idCurso " +
                "WHERE d.idMatricula = ?";

        try (Connection cn = DBConn.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idMatricula);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                DetalleMatricula d = new DetalleMatricula();
                d.setIdDetalle(rs.getInt("idDetalle"));
                d.setIdMatricula(rs.getInt("idMatricula"));
                d.setIdCurso(rs.getInt("idCurso"));
                d.setEstado(rs.getString("estado"));
                d.setCursoNombre(rs.getString("cursoNombre"));
                lista.add(d);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al listar detalles por matrícula", e);
        }

        return lista;
    }

    @Override
    public void registrar(DetalleMatricula d) {
        String sql = "INSERT INTO detallematricula (idMatricula, idCurso, estado) VALUES (?, ?, ?)";

        try (Connection cn = DBConn.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, d.getIdMatricula());
            ps.setInt(2, d.getIdCurso());
            ps.setString(3, d.getEstado());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al registrar detalle de matrícula", e);
        }
    }

    @Override
    public void retirar(int idDetalle) {
        String sql = "UPDATE detallematricula SET estado='retirado' WHERE idDetalle=?";

        try (Connection cn = DBConn.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idDetalle);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("Error al retirar detalle de matrícula", e);
        }
    }
}
