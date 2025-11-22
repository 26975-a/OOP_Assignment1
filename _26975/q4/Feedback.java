package _26975.q4;

public class Feedback extends Bill {
    private int rating; // 1–5
    private String comments;

    public Feedback(int id, String hotelName, String address, String phoneNumber, String email,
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
              paymentMethod, paymentDate);

        if(rating < 1 || rating > 5) throw new RuntimeException("Rating must be 1–5");
        if(comments == null) comments = "";

        this.rating = rating;
        this.comments = comments;
    }

    public int getRating() { return rating; }
    public String getComments() { return comments; }
}