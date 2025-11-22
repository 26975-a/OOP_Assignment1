package _26975.q4;

import java.util.Date;

public class Payment extends Service {
    private String paymentMethod;
    private Date paymentDate;

    public Payment(int id, String hotelName, String address, String phoneNumber, String email,
                   int roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   Date bookingDate, Date checkInDate, Date checkOutDate,
                   String serviceName, double serviceCost,
                   String paymentMethod, Date paymentDate) {
        super(id, hotelName, address, phoneNumber, email,
              roomNumber, roomType, pricePerNight,
              customerName, customerEmail, contactNumber,
              bookingDate, checkInDate, checkOutDate,
              serviceName, serviceCost);

        if(paymentMethod == null || paymentMethod.isEmpty())
            throw new RuntimeException("Payment method required");
        if(paymentDate == null)
            throw new RuntimeException("Payment date required");

        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }

    public String getPaymentMethod() { return paymentMethod; }
    public Date getPaymentDate() { return paymentDate; }
}