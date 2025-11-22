package _26975.q4;

public final class ReservationRecord extends Feedback {

    public ReservationRecord(int id, String hotelName, String address, String phoneNumber, String email,
                             int roomNumber, String roomType, double pricePerNight,
                             String customerName, String customerEmail, String contactNumber,
                             java.util.Date bookingDate, java.util.Date checkInDate, java.util.Date checkOutDate,
                             String serviceName, double serviceCost,
                             String paymentMethod, java.util.Date paymentDate,
                             int rating, String comments) {
        super(id, hotelName, address, phoneNumber, email,
              roomNumber, roomType, pricePerNight,
              customerName, customerEmail, contactNumber,
              bookingDate, checkInDate, checkOutDate,
              serviceName, serviceCost,
              paymentMethod, paymentDate,
              rating, comments);
    }

    public double generateBill() {
        return getRoomCharge() + getServiceCharge();
    }
}