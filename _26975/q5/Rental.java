package _26975.q5;

import java.util.Date;

public class Rental extends Customer {
    private Date rentalDate;
    private Date returnDate;
    private int rentalDays;

    public Rental(int id, String companyName, String address, String phoneNumber,
                  String branchName, String locationCode,
                  String vehicleType, String registrationNumber, double dailyRate,
                  String customerName, String licenseNumber, String contactNumber,
                  Date rentalDate, Date returnDate, int rentalDays) {
        super(id, companyName, address, phoneNumber, branchName, locationCode,
              vehicleType, registrationNumber, dailyRate,
              customerName, licenseNumber, contactNumber);

        if(rentalDate == null || returnDate == null) throw new RuntimeException("Dates required");
        if(rentalDays <= 0) throw new RuntimeException("Rental days must be > 0");

        this.rentalDate = rentalDate;
        this.returnDate = returnDate;
        this.rentalDays = rentalDays;
    }

    public Date getRentalDate() { return rentalDate; }
    public Date getReturnDate() { return returnDate; }
    public int getRentalDays() { return rentalDays; }
}