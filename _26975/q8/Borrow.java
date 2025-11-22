package _26975.q8;

import java.util.Date;

public class Borrow extends Member {
    private Date borrowDate;
    private Date returnDate;

    public Borrow(int id, String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber,
                  Date borrowDate, Date returnDate) throws LibraryDataException {
        super(id, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN,
              memberName, memberId, contactNumber);
        if(borrowDate == null) throw new LibraryDataException("Borrow date required");
        if(returnDate == null) throw new LibraryDataException("Return date required");

        this.borrowDate = borrowDate;
        this.returnDate = returnDate;
    }

    public Date getBorrowDate() { return borrowDate; }
    public Date getReturnDate() { return returnDate; }
}