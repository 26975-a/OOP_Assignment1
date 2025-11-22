package _26975.q10;

public class Product extends Category {
    private String productName;
    private String productCode;
    private double price;

    public Product(int id, String storeName, String address, String email, String categoryName, String categoryCode,
                   String productName, String productCode, double price) throws ShoppingDataException {
        super(id, storeName, address, email, categoryName, categoryCode);
        if(productName == null || productName.isEmpty()) throw new ShoppingDataException("Product name required");
        if(productCode == null || productCode.length() < 3) throw new ShoppingDataException("Product code must be ≥ 3 chars");
        if(price <= 0) throw new ShoppingDataException("Price must be > 0");
        this.productName = productName;
        this.productCode = productCode;
        this.price = price;
    }

    public String getProductName() { return productName; }
    public String getProductCode() { return productCode; }
    public double getPrice() { return price; }
}