package _26975.q4;

public class Service extends Booking {
    private String serviceName;
    private double serviceCost;

    public Service(int id, String hotelName, String address, String phoneNumber, String email,
                   int roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   java.util.Date bookingDate, java.util.Date checkInDate, java.util.Date checkOutDate,
                   String serviceName, double serviceCost) {
        super(id, hotelName, address, phoneNumber, email,
              roomNumber, roomType, pricePerNight,
              customerName, customerEmail, contactNumber,
              bookingDate, checkInDate, checkOutDate);

        if(serviceName == null || serviceName.isEmpty())
            throw new RuntimeException("Service name required");
        if(serviceCost <= 0)
            throw new RuntimeException("Service cost must be > 0");

        this.serviceName = serviceName;
        this.serviceCost = serviceCost;
    }

    public String getServiceName() { return serviceName; }
    public double getServiceCost() { return serviceCost; }
}