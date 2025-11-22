package _26975.q8;

public class Member extends Book {
    private String memberName;
    private int memberId;
    private String contactNumber;

    public Member(int id, String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber) throws LibraryDataException {
        super(id, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN);
        if(memberName == null || memberName.isEmpty()) throw new LibraryDataException("Member name required");
        if(memberId <= 0) throw new LibraryDataException("Member ID must be > 0");
        if(contactNumber == null || !contactNumber.matches("\\d{10}")) throw new LibraryDataException("Phone must be 10 digits");

        this.memberName = memberName;
        this.memberId = memberId;
        this.contactNumber = contactNumber;
    }

    public String getMemberName() { return memberName; }
    public int getMemberId() { return memberId; }
    public String getContactNumber() { return contactNumber; }
}