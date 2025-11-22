package _26975.q8;

public class Library extends Entity {
    private String libraryName;
    private String location;
    private String phoneNumber;

    public Library(int id, String libraryName, String location, String phoneNumber) throws LibraryDataException {
        super(id);
        if(libraryName == null || libraryName.isEmpty()) throw new LibraryDataException("Library name required");
        if(location == null || location.isEmpty()) throw new LibraryDataException("Location required");
        if(phoneNumber == null || !phoneNumber.matches("\\d{10}")) throw new LibraryDataException("Phone must be 10 digits");

        this.libraryName = libraryName;
        this.location = location;
        this.phoneNumber = phoneNumber;
    }

    public String getLibraryName() { return libraryName; }
    public String getLocation() { return location; }
    public String getPhoneNumber() { return phoneNumber; }
}