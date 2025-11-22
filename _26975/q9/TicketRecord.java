package _26975.q9;

public final class TicketRecord extends Invoice {
    public TicketRecord(int id, String airlineName, String address, String contactEmail,
                        String flightNumber, String destination, String departureTime,
                        String passengerName, String passportNumber, String nationality,
                        String seatNumber, String seatType,
                        String ticketNumber, double price,
                        double baggageWeight, double baggageFee,
                        java.util.Date paymentDate, String paymentMode) throws AirlineDataException {
        super(id, airlineName, address, contactEmail, flightNumber, destination, departureTime,
              passengerName, passportNumber, nationality, seatNumber, seatType,
              ticketNumber, price, baggageWeight, baggageFee, paymentDate, paymentMode);
    }
}