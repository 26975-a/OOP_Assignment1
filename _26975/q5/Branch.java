package _26975.q5;

public class Branch extends Company {
    private String branchName;
    private String locationCode;

    public Branch(int id, String companyName, String address, String phoneNumber,
                  String branchName, String locationCode) {
        super(id, companyName, address, phoneNumber);
        if(branchName == null || branchName.isEmpty()) throw new RuntimeException("Branch name required");
        if(locationCode == null || locationCode.length() < 3) throw new RuntimeException("Location code invalid");

        this.branchName = branchName;
        this.locationCode = locationCode;
    }

    public String getBranchName() { return branchName; }
    public String getLocationCode() { return locationCode; }
}