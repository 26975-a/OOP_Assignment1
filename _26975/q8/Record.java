package _26975.q8;

public class Record extends Payment {
    private double totalFine;

    public Record(int id, String libraryName, String location, String phoneNumber,
                  String sectionName, String sectionCode,
                  String title, String author, String ISBN,
                  String memberName, int memberId, String contactNumber,
                  java.util.Date borrowDate, java.util.Date returnDate,
                  double fineAmount, int daysLate,
                  java.util.Date paymentDate, String paymentMode) throws LibraryDataException {
        super(id, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN,
              memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate, paymentDate, paymentMode);

        this.totalFine = getFineAmount() * getDaysLate();
    }

    public double getTotalFine() { return totalFine; }
}