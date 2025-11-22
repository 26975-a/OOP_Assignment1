package _26975.q9;

public class Airline extends Entity {
    private String airlineName;
    private String address;
    private String contactEmail;

    public Airline(int id, String airlineName, String address, String contactEmail) throws AirlineDataException {
        super(id);
        if(airlineName == null || airlineName.isEmpty()) throw new AirlineDataException("Airline name required");
        if(address == null || address.isEmpty()) throw new AirlineDataException("Address required");
        if(contactEmail == null || !contactEmail.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) throw new AirlineDataException("Invalid email");

        this.airlineName = airlineName;
        this.address = address;
        this.contactEmail = contactEmail;
    }

    public String getAirlineName() { return airlineName; }
    public String getAddress() { return address; }
    public String getContactEmail() { return contactEmail; }
}