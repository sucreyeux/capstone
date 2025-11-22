package lostandfound.model;

import java.util.Date;

public class LostItem {
    private String studentName;
    private String section;
    private String strand;
    private String contact;
    private String itemName;
    private String description;
    private String locationLost;
    private Date dateLost;

    public LostItem(String studentName, String section, String strand, String contact,
                    String itemName, String description, String locationLost, Date dateLost) {
        this.studentName = studentName;
        this.section = section;
        this.strand = strand;
        this.contact = contact;
        this.itemName = itemName;
        this.description = description;
        this.locationLost = locationLost;
        this.dateLost = dateLost;
    }

    // Getters
    public String getStudentName() { return studentName; }
    public String getSection() { return section; }
    public String getStrand() { return strand; }
    public String getContact() { return contact; }
    public String getItemName() { return itemName; }
    public String getDescription() { return description; }
    public String getLocationLost() { return locationLost; }
    public Date getDateLost() { return dateLost; }
}
