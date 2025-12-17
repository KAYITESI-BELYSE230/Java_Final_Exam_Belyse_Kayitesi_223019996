import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeathDAO {

    // Add death and update citizen status
    public boolean addDeath(int citizenId, String dateOfDeath, String cause) {

        String insertDeath = "INSERT INTO deaths (citizen_id, date_of_death, cause) VALUES (?, ?, ?)";
        String updateCitizen = "UPDATE citizens SET status=? WHERE id=?";

        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false);

            PreparedStatement ps1 = conn.prepareStatement(insertDeath);
            ps1.setInt(1, citizenId);
            ps1.setDate(2, Date.valueOf(dateOfDeath));
            ps1.setString(3, cause);
            ps1.executeUpdate();

            PreparedStatement ps2 = conn.prepareStatement(updateCitizen);
            ps2.setString(1, "Deceased");
            ps2.setInt(2, citizenId);
            ps2.executeUpdate();

            conn.commit();
            return true;

        } catch (Exception ex) {
            ex.printStackTrace();
            try { if (conn != null) conn.rollback(); } catch (Exception e) {}
            return false;

        } finally {
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

    // Get all death records
    public List<String[]> getAllDeaths() {

        List<String[]> list = new ArrayList<>();

        String sql =
            "SELECT d.id, c.full_name, d.date_of_death, d.cause " +
            "FROM deaths d JOIN citizens c ON d.citizen_id = c.id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("id"),
                    rs.getString("full_name"),
                    rs.getString("date_of_death"),
                    rs.getString("cause")
                });
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return list;
    }
    // Update death
    public boolean updateDeath(int id, String dod, String cause) {
        String sql = "UPDATE deaths SET date_of_death=?, cause=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

        	ps.setDate(1, Date.valueOf(dod));
            ps.setString(2, cause);
            ps.setInt(3, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Delete death record
    public boolean deleteDeath(int id) {

        String sql = "DELETE FROM deaths WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;

        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
