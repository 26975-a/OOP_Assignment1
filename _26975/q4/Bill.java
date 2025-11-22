package _26975.q4;

public class Bill extends Payment {
    private double roomCharge;
    private double serviceCharge;
    private double totalBill;

    public Bill(int id, String hotelName, String address, String phoneNumber, String email,
                int roomNumber, String roomType, double pricePerNight,
                String customerName, String customerEmail, String contactNumber,
                java.util.Date bookingDate, java.util.Date checkInDate, java.util.Date checkOutDate,
                String serviceName, double serviceCost,
                String paymentMethod, java.util.Date paymentDate) {
        super(id, hotelName, address, phoneNumber, email,
              roomNumber, roomType, pricePerNight,
              customerName, customerEmail, contactNumber,
              bookingDate, checkInDate, checkOutDate,
              serviceName, serviceCost,
              paymentMethod, paymentDate);

        this.roomCharge = pricePerNight;
        this.serviceCharge = serviceCost;
        this.totalBill = roomCharge + serviceCharge;
    }

    public double getRoomCharge() { return roomCharge; }
    public double getServiceCharge() { return serviceCharge; }
    public double getTotalBill() { return totalBill; }
}