package dao;

import model.Student;
import util.DBConnection;

import java.sql.*;
import java.util.*;

// Implémentation concrète : tout le code SQL est ici
public class StudentDAOImpl implements StudentDAO {

    // ── Ajouter un étudiant ──────────────────────────────
    @Override
    public void add(Student s) {
        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ── Récupérer tous les étudiants ─────────────────────
    @Override
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY id DESC";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(lire(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    // ── Trouver un étudiant par son ID ───────────────────
    @Override
    public Student getById(long id) {
        String sql = "SELECT * FROM students WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return lire(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    // ── Modifier un étudiant ─────────────────────────────
    @Override
    public void update(Student s) {
        String sql = "UPDATE students SET name=?, email=?, course=? WHERE id=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getCourse());
            ps.setLong(4, s.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ── Supprimer un étudiant ────────────────────────────
    @Override
    public void delete(long id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // ── Convertir une ligne SQL en objet Student ─────────
    private Student lire(ResultSet rs) throws SQLException {
        return new Student(
            rs.getLong("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course")
        );
    }
}
