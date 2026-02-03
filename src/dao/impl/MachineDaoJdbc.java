package dao.impl;

import config.DB;
import dao.MachineDao;
import model.Machine;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MachineDaoJdbc implements MachineDao {

    @Override
    public Machine create(Machine m) {
        String sql = "INSERT INTO machine(reference,type,etat) VALUES (?,?,?)";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, m.getReference());
            ps.setString(2, m.getType());
            ps.setString(3, m.getEtat());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) m.setId(rs.getInt(1));
            return m;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Machine m) {
        String sql = "UPDATE machine SET reference=?, type=?, etat=? WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, m.getReference());
            ps.setString(2, m.getType());
            ps.setString(3, m.getEtat());
            ps.setInt(4, m.getId());
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM machine WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Machine findById(int id) {
        String sql = "SELECT * FROM machine WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            return new Machine(
                rs.getInt("id"),
                rs.getString("reference"),
                rs.getString("type"),
                rs.getString("etat")
            );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Machine> findAll() {
        List<Machine> list = new ArrayList<>();
        String sql = "SELECT * FROM machine";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Machine(
                    rs.getInt("id"),
                    rs.getString("reference"),
                    rs.getString("type"),
                    rs.getString("etat")
                ));
            }
            return list;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
