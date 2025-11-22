package _26975.q4;

import java.util.Date;

public class Booking extends Customer {
    private Date bookingDate;
    private Date checkInDate;
    private Date checkOutDate;

    public Booking(int id, String hotelName, String address, String phoneNumber, String email,
                   int roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   Date bookingDate, Date checkInDate, Date checkOutDate) {
        super(id, hotelName, address, phoneNumber, email,
              roomNumber, roomType, pricePerNight,
              customerName, customerEmail, contactNumber);

        if(bookingDate == null || checkInDate == null || checkOutDate == null)
            throw new RuntimeException("Dates required");

        this.bookingDate = bookingDate;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
    }

    public Date getBookingDate() { return bookingDate; }
    public Date getCheckInDate() { return checkInDate; }
    public Date getCheckOutDate() { return checkOutDate; }
}