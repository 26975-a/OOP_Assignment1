package _26975.q2;

public class Entity {
    private int id;
    private String createdDate;
    private String updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("ID must be > 0");
        if (createdDate == null || createdDate.trim().isEmpty())
            throw new SchoolDataException("Created date cannot be null/empty");
        if (updatedDate == null || updatedDate.trim().isEmpty())
            throw new SchoolDataException("Updated date cannot be null/empty");
        this.id = id;
        this.createdDate = createdDate.trim();
        this.updatedDate = updatedDate.trim();
    }

    public int getId() { return id; }
    public String getCreatedDate() { return createdDate; }
    public String getUpdatedDate() { return updatedDate; }
}
