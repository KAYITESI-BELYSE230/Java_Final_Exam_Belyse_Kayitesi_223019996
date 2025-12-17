import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CitizenDAO {

    // Add citizen
    public boolean addCitizen(String fullName, String gender, String dob) {
        String sql = "INSERT INTO citizens (full_name, gender, date_of_birth, status) VALUES (?, ?, ?, 'Alive')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, gender);
            ps.setDate(3, Date.valueOf(dob));
            return ps.executeUpdate() == 1;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Get all citizens
    public List<String[]> getAllCitizens() {
        List<String[]> citizens = new ArrayList<String[]>();
        String sql = "SELECT id, full_name, gender, date_of_birth, status FROM citizens";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String[] row = new String[5];
                row[0] = String.valueOf(rs.getInt("id"));
                row[1] = rs.getString("full_name");
                row[2] = rs.getString("gender");
                row[3] = rs.getDate("date_of_birth").toString();
                row[4] = rs.getString("status");
                citizens.add(row);
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return citizens;
    }

    // Update citizen
    public boolean updateCitizen(int id, String fullName, String gender, String dob) {
        String sql = "UPDATE citizens SET full_name=?, gender=?, date_of_birth=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, gender);
            ps.setDate(3, Date.valueOf(dob));
            ps.setInt(4, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Delete citizen
    public boolean deleteCitizen(int id) {
        String sql = "DELETE FROM citizens WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

 // ===== REPORT METHODS =====

 // Total citizens
 public int getTotalCitizens() {
     return getCount("SELECT COUNT(*) FROM citizens");
 }

 // Alive
 public int getAliveCitizens() {
     return getCount("SELECT COUNT(*) FROM citizens WHERE status='Alive'");
 }

 public int getAliveMaleCitizens() {
     return getCount("SELECT COUNT(*) FROM citizens WHERE status='Alive' AND gender='Male'");
 }

 public int getAliveFemaleCitizens() {
     return getCount("SELECT COUNT(*) FROM citizens WHERE status='Alive' AND gender='Female'");
 }

 // Deceased
 public int getDeceasedCitizens() {
     return getCount("SELECT COUNT(*) FROM citizens WHERE status='Deceased'");
 }

 public int getDeceasedMaleCitizens() {
     return getCount("SELECT COUNT(*) FROM citizens WHERE status='Deceased' AND gender='Male'");
 }

 public int getDeceasedFemaleCitizens() {
     return getCount("SELECT COUNT(*) FROM citizens WHERE status='Deceased' AND gender='Female'");
 }

 // Helper method
 private int getCount(String sql) {
     try (Connection conn = DBConnection.getConnection();
          PreparedStatement ps = conn.prepareStatement(sql);
          ResultSet rs = ps.executeQuery()) {

         if (rs.next()) return rs.getInt(1);

     } catch (SQLException ex) {
         ex.printStackTrace();
     }
     return 0;
 }
}
