package dao.impl;

import config.DB;
import dao.TechnicienDao;
import model.Technicien;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TechnicienDaoJdbc implements TechnicienDao {

    @Override
    public Technicien create(Technicien t) {
        String sql = "INSERT INTO technicien(nom,specialite,email) VALUES (?,?,?)";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, t.getNom());
            ps.setString(2, t.getSpecialite());
            ps.setString(3, t.getEmail());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) t.setId(rs.getInt(1));
            return t;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Technicien t) {
        String sql = "UPDATE technicien SET nom=?, specialite=?, email=? WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, t.getNom());
            ps.setString(2, t.getSpecialite());
            ps.setString(3, t.getEmail());
            ps.setInt(4, t.getId());
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM technicien WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Technicien findById(int id) {
        String sql = "SELECT * FROM technicien WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            return new Technicien(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("specialite"),
                rs.getString("email")
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
public List<Technicien> findAll() {
    List<Technicien> list = new ArrayList<>();
    String sql = "SELECT * FROM technicien";

    try (Connection c = DB.getConnection();
         PreparedStatement ps = c.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(new Technicien(
                rs.getInt("id"),
                rs.getString("nom"),
                rs.getString("specialite"),
                rs.getString("email")
            ));
        }

        return list;  // ✅ IMPORTANT

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
   }
}

