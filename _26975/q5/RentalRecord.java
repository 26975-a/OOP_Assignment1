package _26975.q5;

public final class RentalRecord extends Invoice {
    public RentalRecord(int id, String companyName, String address, String phoneNumber,
                        String branchName, String locationCode,
                        String vehicleType, String registrationNumber, double dailyRate,
                        String customerName, String licenseNumber, String contactNumber,
                        java.util.Date rentalDate, java.util.Date returnDate, int rentalDays,
                        double rentalCharge, double penaltyCharge,
                        String paymentMode, String transactionId) {
        super(id, companyName, address, phoneNumber, branchName, locationCode,
              vehicleType, registrationNumber, dailyRate,
              customerName, licenseNumber, contactNumber,
              rentalDate, returnDate, rentalDays,
              rentalCharge, penaltyCharge,
              paymentMode, transactionId);
    }

    public double calculateTotalCharge() {
        return getTotalCharge();
    }
}