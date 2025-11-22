package _26975.q10;

public class Store extends Entity {
    private String storeName;
    private String address;
    private String email;

    public Store(int id, String storeName, String address, String email) throws ShoppingDataException {
        super(id);
        if(storeName == null || storeName.isEmpty()) throw new ShoppingDataException("Store name required");
        if(address == null || address.isEmpty()) throw new ShoppingDataException("Address required");
        if(email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.\\w+$")) throw new ShoppingDataException("Invalid email");

        this.storeName = storeName;
        this.address = address;
        this.email = email;
    }

    public String getStoreName() { return storeName; }
    public String getAddress() { return address; }
    public String getEmail() { return email; }
}