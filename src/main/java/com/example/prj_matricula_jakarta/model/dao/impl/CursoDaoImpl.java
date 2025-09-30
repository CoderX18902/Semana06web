package com.example.prj_matricula_jakarta.model.dao.impl;

import com.example.prj_matricula_jakarta.model.dao.CursoDao;
import com.example.prj_matricula_jakarta.util.DBConn;
import com.example.prj_matricula_jakarta.model.entities.Curso;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDaoImpl implements CursoDao {

    @Override
    public List<Curso> listar() {
        List<Curso> lista = new ArrayList<>();
        String sql = "SELECT idCurso, nombre, creditos FROM Curso";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Curso c = new Curso();
                c.setIdCurso(rs.getInt("idCurso"));
                c.setNombre(rs.getString("nombre"));
                c.setCreditos(rs.getInt("creditos"));
                lista.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    @Override
    public void registrar(Curso c) {
        String sql = "INSERT INTO Curso(nombre, creditos) VALUES (?, ?)";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getCreditos());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void actualizar(Curso c) {
        String sql = "UPDATE Curso SET nombre=?, creditos=? WHERE idCurso=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getCreditos());
            ps.setInt(3, c.getIdCurso());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void eliminar(int idCurso) {
        String sqlDetalle = "DELETE FROM detallematricula WHERE idCurso=?";
        String sqlCurso = "DELETE FROM curso WHERE idCurso=?";

        try (Connection con = DBConn.getConnection()) {

            // 1️⃣ eliminar primero los detalles relacionados
            try (PreparedStatement psDetalle = con.prepareStatement(sqlDetalle)) {
                psDetalle.setInt(1, idCurso);
                int filasDetalle = psDetalle.executeUpdate();
                System.out.println("Detalles eliminados: " + filasDetalle);
            }

            // 2️⃣ luego eliminar el curso
            try (PreparedStatement psCurso = con.prepareStatement(sqlCurso)) {
                psCurso.setInt(1, idCurso);
                int filasCurso = psCurso.executeUpdate();
                System.out.println("Curso eliminado: " + filasCurso);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Curso buscar(int idCurso) {
        Curso c = null;
        String sql = "SELECT idCurso, nombre, creditos FROM Curso WHERE idCurso=?";
        try (Connection con = DBConn.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCurso);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    c = new Curso();
                    c.setIdCurso(rs.getInt("idCurso"));
                    c.setNombre(rs.getString("nombre"));
                    c.setCreditos(rs.getInt("creditos"));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }
}

