package _26975.q8;

public class Section extends Library {
    private String sectionName;
    private String sectionCode;

    public Section(int id, String libraryName, String location, String phoneNumber,
                   String sectionName, String sectionCode) throws LibraryDataException {
        super(id, libraryName, location, phoneNumber);
        if(sectionName == null || sectionName.isEmpty()) throw new LibraryDataException("Section name required");
        if(sectionCode == null || sectionCode.length() < 3) throw new LibraryDataException("Section code invalid");
        this.sectionName = sectionName;
        this.sectionCode = sectionCode;
    }

    public String getSectionName() { return sectionName; }
    public String getSectionCode() { return sectionCode; }
}