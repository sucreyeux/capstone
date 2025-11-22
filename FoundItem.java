package lostandfound.model;

import java.util.Date;

public class FoundItem {
    private String studentName;
    private String section;
    private String strand;
    private String contact;
    private String itemName;
    private String description;
    private String locationFound;
    private Date dateFound;

    public FoundItem(String studentName, String section, String strand, String contact,
                     String itemName, String description, String locationFound,
                     Date dateFound) {
        this.studentName = studentName;
        this.section = section;
        this.strand = strand;
        this.contact = contact;
        this.itemName = itemName;
        this.description = description;
        this.locationFound = locationFound;
        this.dateFound = dateFound;
    }

    public String getStudentName() { return studentName; }
    public String getSection() { return section; }
    public String getStrand() { return strand; }
    public String getContact() { return contact; }
    public String getItemName() { return itemName; }
    public String getDescription() { return description; }
    public String getLocationFound() { return locationFound; }
    public Date getDateFound() { return dateFound; }
}
