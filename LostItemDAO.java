package lostandfound.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import lostandfound.db.DBConnection;
import lostandfound.model.LostItem;

public class LostItemDAO {
    public boolean insertLostItem(LostItem item) {
        String sql = "INSERT INTO lost_items (student_name, section, strand, contact, item_name, description, location_lost, date_lost) "
                   + "VALUES (?,?,?,?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, item.getStudentName());
            ps.setString(2, item.getSection());
            ps.setString(3, item.getStrand());
            ps.setString(4, item.getContact());
            ps.setString(5, item.getItemName());
            ps.setString(6, item.getDescription());
            ps.setString(7, item.getLocationLost());
            ps.setDate(8, new java.sql.Date(item.getDateLost().getTime()));

            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Insert Lost Error: " + e.getMessage());
            return false;
        }
    }
}
