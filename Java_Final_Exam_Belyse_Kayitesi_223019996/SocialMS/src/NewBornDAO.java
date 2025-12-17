import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NewBornDAO {

    // Add a newborn
    public boolean addNewborn(String fullName, String gender, String dob, String motherName) {
        String sql = "INSERT INTO newborns (full_name, gender, date_of_birth, mother_name) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fullName);
            ps.setString(2, gender);
            ps.setDate(3, Date.valueOf(dob));
            ps.setString(4, motherName);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // List all newborns
    public List<String[]> getAllNewborns() {
        List<String[]> list = new ArrayList<>();
        String sql = "SELECT id, full_name, gender, date_of_birth, mother_name FROM newborns";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String[] row = new String[5];
                row[0] = String.valueOf(rs.getInt("id"));
                row[1] = rs.getString("full_name");
                row[2] = rs.getString("gender");
                row[3] = rs.getDate("date_of_birth").toString();
                row[4] = rs.getString("mother_name");
                list.add(row);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return list;
    }
    // Update newborn
    public boolean updateNewborn(int id, String fullName, String gender, String dob, String mothername) {
        String sql = "UPDATE newborns SET full_name=?, gender=?, date_of_birth=?, mother_name=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, fullName);
            ps.setString(2, gender);
            ps.setDate(3, Date.valueOf(dob));
            ps.setString(4, mothername);
            ps.setInt(5, id);
            return ps.executeUpdate() == 1;

        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // Delete newborn
    public boolean deleteNewborn(int id) {
        String sql = "DELETE FROM newborns WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}
