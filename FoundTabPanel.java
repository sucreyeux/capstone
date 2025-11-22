// FoundTabPanel.java
package lostandfound.ui;

import java.sql.*;
import java.text.*;
import java.util.Date;
import javax.swing.*;
import lostandfound.dao.FoundItemDAO;
import lostandfound.db.DBConnection;
import lostandfound.model.FoundItem;

public class FoundTabPanel extends JPanel {

    public FoundTabPanel() {
        setLayout(null);

        JLabel lblTitle = new JLabel("Report Found Item");
        lblTitle.setBounds(20, 10, 200, 25);
        add(lblTitle);

        JLabel lblName = new JLabel("Student Name:");
        lblName.setBounds(20, 50, 120, 25);
        add(lblName);
        JTextField txtName = new JTextField();
        txtName.setBounds(150, 50, 200, 25);
        add(txtName);

        JLabel lblSection = new JLabel("Section:");
        lblSection.setBounds(20, 90, 120, 25);
        add(lblSection);
        JTextField txtSection = new JTextField();
        txtSection.setBounds(150, 90, 100, 25);
        add(txtSection);

        JLabel lblStrand = new JLabel("Strand:");
        lblStrand.setBounds(270, 90, 80, 25);
        add(lblStrand);
        JTextField txtStrand = new JTextField();
        txtStrand.setBounds(320, 90, 100, 25);
        add(txtStrand);

        JLabel lblContact = new JLabel("Contact:");
        lblContact.setBounds(20, 130, 120, 25);
        add(lblContact);
        JTextField txtContact = new JTextField();
        txtContact.setBounds(150, 130, 200, 25);
        add(txtContact);

        JLabel lblItem = new JLabel("Item Name:");
        lblItem.setBounds(20, 170, 120, 25);
        add(lblItem);
        JTextField txtItem = new JTextField();
        txtItem.setBounds(150, 170, 200, 25);
        add(txtItem);

        JLabel lblDesc = new JLabel("Description:");
        lblDesc.setBounds(20, 210, 120, 25);
        add(lblDesc);
        JTextArea txtDesc = new JTextArea();
        txtDesc.setBounds(150, 210, 200, 50);
        add(txtDesc);

        JLabel lblLoc = new JLabel("Location Found:");
        lblLoc.setBounds(20, 270, 140, 25);
        add(lblLoc);
        JTextField txtLoc = new JTextField();
        txtLoc.setBounds(150, 270, 200, 25);
        add(txtLoc);

        JLabel lblDate = new JLabel("Date Found (yyyy-MM-dd):");
        lblDate.setBounds(20, 310, 150, 25);
        add(lblDate);
        JFormattedTextField txtDate = new JFormattedTextField(new SimpleDateFormat("yyyy-MM-dd"));
        txtDate.setBounds(180, 310, 170, 25);
        add(txtDate);

        JButton btnSubmit = new JButton("Submit Found Item");
        btnSubmit.setBounds(150, 350, 200, 30);
        add(btnSubmit);

        btnSubmit.addActionListener(e -> {
            String contact = txtContact.getText();
            if (!contact.matches("\\+?\\d{7,15}")) {
                JOptionPane.showMessageDialog(this, "Invalid contact number.");
                return;
            }

            Date dateFound;
            try {
                dateFound = new SimpleDateFormat("yyyy-MM-dd").parse(txtDate.getText());
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "Invalid date format.");
                return;
            }

            FoundItem item = new FoundItem(
                    txtName.getText(),
                    txtSection.getText(),
                    txtStrand.getText(),
                    contact,
                    txtItem.getText(),
                    txtDesc.getText(),
                    txtLoc.getText(),
                    dateFound
            );

            // Check Lost Items first
            try (Connection con = DBConnection.getConnection()) {
                String sql = "SELECT student_name, section, strand, contact, item_name, description, location_lost, date_lost " +
                             "FROM lost_items WHERE item_name LIKE ? OR description LIKE ?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, "%" + txtItem.getText() + "%");
                pst.setString(2, "%" + txtDesc.getText() + "%");
                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    StringBuilder matches = new StringBuilder("Similar lost items found:\n\n");
                    do {
                        matches.append("Item: ").append(rs.getString("item_name"))
                               .append("\nDescription: ").append(rs.getString("description"))
                               .append("\nStudent: ").append(rs.getString("student_name"))
                               .append("\nSection: ").append(rs.getString("section"))
                               .append("\nStrand: ").append(rs.getString("strand"))
                               .append("\nContact: ").append(rs.getString("contact"))
                               .append("\nLocation Lost: ").append(rs.getString("location_lost"))
                               .append("\nDate Lost: ").append(rs.getDate("date_lost"));
                    } while (rs.next());
                    JOptionPane.showMessageDialog(this, matches.toString(), "Match Found", JOptionPane.INFORMATION_MESSAGE);
                    return;
                }

            } catch (Exception ex) {
                System.out.println("Search Lost Error: " + ex.getMessage());
            }

            // Insert found item
            try {
                FoundItemDAO dao = new FoundItemDAO();
                if (dao.insertFoundItem(item)) {
                    JOptionPane.showMessageDialog(this, "Found item submitted.");
                    txtName.setText(""); txtSection.setText(""); txtStrand.setText("");
                    txtContact.setText(""); txtItem.setText(""); txtDesc.setText(""); txtLoc.setText(""); txtDate.setText("");
                } else {
                    JOptionPane.showMessageDialog(this, "Submission failed.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Database insert error: " + ex.getMessage());
            }
        });
    }
}
