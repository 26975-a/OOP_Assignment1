package _26975.q4;

public class Hotel extends Entity {
    private String hotelName;
    private String address;
    private String phoneNumber;
    private String email;

    public Hotel(int id, String hotelName, String address, String phoneNumber, String email) {
        super(id);
        if(hotelName == null || hotelName.isEmpty()) throw new RuntimeException("Hotel name required");
        if(address == null || address.isEmpty()) throw new RuntimeException("Address required");
        if(phoneNumber == null || !phoneNumber.matches("\\d{10}")) throw new RuntimeException("Phone invalid");
        if(email == null || !email.contains("@")) throw new RuntimeException("Email invalid");

        this.hotelName = hotelName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getHotelName() { return hotelName; }
    public String getAddress() { return address; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }
}