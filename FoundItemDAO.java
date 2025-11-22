// FoundItemDAO.java
package lostandfound.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import lostandfound.db.DBConnection;
import lostandfound.model.FoundItem;

public class FoundItemDAO {
    public boolean insertFoundItem(FoundItem item) {
        String sql = "INSERT INTO found_items(student_name, section, strand, contact, item_name, description, location_found, date_found) VALUES(?,?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, item.getStudentName());
            ps.setString(2, item.getSection());
            ps.setString(3, item.getStrand());
            ps.setString(4, item.getContact());
            ps.setString(5, item.getItemName());
            ps.setString(6, item.getDescription());
            ps.setString(7, item.getLocationFound());
            ps.setDate(8, new java.sql.Date(item.getDateFound().getTime()));

            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Insert Found Error: " + e.getMessage());
            return false;
        }
    }
}
