package _26975.q8;

import java.util.Date;

public class Payment extends Fine {
    private Date paymentDate;
    private String paymentMode;

    public Payment(int id, String libraryName, String location, String phoneNumber,
                   String sectionName, String sectionCode,
                   String title, String author, String ISBN,
                   String memberName, int memberId, String contactNumber,
                   Date borrowDate, Date returnDate,
                   double fineAmount, int daysLate,
                   Date paymentDate, String paymentMode) throws LibraryDataException {
        super(id, libraryName, location, phoneNumber, sectionName, sectionCode, title, author, ISBN,
              memberName, memberId, contactNumber, borrowDate, returnDate, fineAmount, daysLate);

        if(paymentDate == null) throw new LibraryDataException("Payment date required");
        if(paymentMode == null || paymentMode.isEmpty()) throw new LibraryDataException("Payment mode required");

        this.paymentDate = paymentDate;
        this.paymentMode = paymentMode;
    }

    public Date getPaymentDate() { return paymentDate; }
    public String getPaymentMode() { return paymentMode; }
}