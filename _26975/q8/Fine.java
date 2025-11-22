package _26975.q8;

public class Fine extends Borrow {
    private double fineAmount;
    private int daysLate;

    public Fine(int id, String libraryName, String location, String phoneNumber,
                String sectionName, String sectionCode,
                String title, String author, String ISBN,
                String memberName, int memberId, String contactNumber,
                java.util.Date borrowDate, java.util.Date returnDate,
                double fineAmount, int daysLate) throws LibraryDataException {
        super(id, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN,
              memberName, memberId, contactNumber, borrowDate, returnDate);

        if(fineAmount < 0) throw new LibraryDataException("Fine cannot be negative");
        if(daysLate < 0) throw new LibraryDataException("Days late cannot be negative");

        this.fineAmount = fineAmount;
        this.daysLate = daysLate;
    }

    public double getFineAmount() { return fineAmount; }
    public int getDaysLate() { return daysLate; }
}