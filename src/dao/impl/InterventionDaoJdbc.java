package dao.impl;

import config.DB;
import dao.InterventionDao;
import model.Intervention;
import model.Machine;
import model.Technicien;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class InterventionDaoJdbc implements InterventionDao {

    // --- Helper: map ResultSet row -> Intervention (with Machine & Technicien)
    private Intervention mapIntervention(ResultSet rs) throws Exception {
        Machine m = new Machine(
                rs.getInt("m_id"),
                rs.getString("reference"),
                rs.getString("m_type"),
                rs.getString("etat")
        );

        Technicien t = new Technicien(
                rs.getInt("t_id"),
                rs.getString("nom"),
                rs.getString("specialite"),
                rs.getString("email")
        );

        return new Intervention(
                rs.getInt("id"),
                m,
                t,
                rs.getDate("date_intervention"),
                rs.getInt("duree_minutes"),
                rs.getString("type")
        );
    }

    @Override
    public Intervention create(Intervention i) {
        String sql = "INSERT INTO intervention(machine_id, technicien_id, date_intervention, duree_minutes, type) " +
                     "VALUES (?,?,?,?,?)";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, i.getMachine().getId());
            ps.setInt(2, i.getTechnicien().getId());
            ps.setDate(3, i.getDateIntervention());
            ps.setInt(4, i.getDureeMinutes());
            ps.setString(5, i.getType());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) i.setId(rs.getInt(1));
            return i;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean update(Intervention i) {
        String sql = "UPDATE intervention SET machine_id=?, technicien_id=?, date_intervention=?, duree_minutes=?, type=? " +
                     "WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, i.getMachine().getId());
            ps.setInt(2, i.getTechnicien().getId());
            ps.setDate(3, i.getDateIntervention());
            ps.setInt(4, i.getDureeMinutes());
            ps.setString(5, i.getType());
            ps.setInt(6, i.getId());
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM intervention WHERE id=?";
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Intervention findById(int id) {
        String sql =
                "SELECT i.id, i.date_intervention, i.duree_minutes, i.type, " +
                "       m.id AS m_id, m.reference, m.type AS m_type, m.etat, " +
                "       t.id AS t_id, t.nom, t.specialite, t.email " +
                "FROM intervention i " +
                "JOIN machine m ON i.machine_id = m.id " +
                "JOIN technicien t ON i.technicien_id = t.id " +
                "WHERE i.id=?";

        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (!rs.next()) return null;

            return mapIntervention(rs);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Intervention> findAll() {
        String sql =
                "SELECT i.id, i.date_intervention, i.duree_minutes, i.type, " +
                "       m.id AS m_id, m.reference, m.type AS m_type, m.etat, " +
                "       t.id AS t_id, t.nom, t.specialite, t.email " +
                "FROM intervention i " +
                "JOIN machine m ON i.machine_id = m.id " +
                "JOIN technicien t ON i.technicien_id = t.id " +
                "ORDER BY i.date_intervention DESC, i.id DESC";

        List<Intervention> list = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapIntervention(rs));
            }
            return list;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Intervention> findByMachine(int machineId) {
        String sql =
                "SELECT i.id, i.date_intervention, i.duree_minutes, i.type, " +
                "       m.id AS m_id, m.reference, m.type AS m_type, m.etat, " +
                "       t.id AS t_id, t.nom, t.specialite, t.email " +
                "FROM intervention i " +
                "JOIN machine m ON i.machine_id = m.id " +
                "JOIN technicien t ON i.technicien_id = t.id " +
                "WHERE m.id=? " +
                "ORDER BY i.date_intervention DESC, i.id DESC";

        List<Intervention> list = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, machineId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapIntervention(rs));
            }
            return list;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Intervention> findByTechnicien(int technicienId) {
        String sql =
                "SELECT i.id, i.date_intervention, i.duree_minutes, i.type, " +
                "       m.id AS m_id, m.reference, m.type AS m_type, m.etat, " +
                "       t.id AS t_id, t.nom, t.specialite, t.email " +
                "FROM intervention i " +
                "JOIN machine m ON i.machine_id = m.id " +
                "JOIN technicien t ON i.technicien_id = t.id " +
                "WHERE t.id=? " +
                "ORDER BY i.date_intervention DESC, i.id DESC";

        List<Intervention> list = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, technicienId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapIntervention(rs));
            }
            return list;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // --- Stats: interventions per month (YYYY-MM -> count)
    @Override
    public Map<String, Integer> countByMonth() {
        String sql =
                "SELECT DATE_FORMAT(date_intervention, '%Y-%m') ym, COUNT(*) c " +
                "FROM intervention " +
                "GROUP BY ym " +
                "ORDER BY ym";

        Map<String, Integer> out = new LinkedHashMap<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                out.put(rs.getString("ym"), rs.getInt("c"));
            }
            return out;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // --- Stats: pannes fréquentes (type -> count)
    @Override
    public List<Object[]> pannesFrequentes() {
        String sql =
                "SELECT type, COUNT(*) c " +
                "FROM intervention " +
                "GROUP BY type " +
                "ORDER BY c DESC";

        List<Object[]> out = new ArrayList<>();
        try (Connection c = DB.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                out.add(new Object[]{ rs.getString("type"), rs.getInt("c") });
            }
            return out;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
