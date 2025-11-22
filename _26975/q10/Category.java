package _26975.q10;

public class Category extends Store {
    private String categoryName;
    private String categoryCode;

    public Category(int id, String storeName, String address, String email, String categoryName, String categoryCode) throws ShoppingDataException {
        super(id, storeName, address, email);
        if(categoryName == null || categoryName.isEmpty()) throw new ShoppingDataException("Category name required");
        if(categoryCode == null || categoryCode.length() < 3) throw new ShoppingDataException("Category code must be ≥ 3 chars");
        this.categoryName = categoryName;
        this.categoryCode = categoryCode;
    }

    public String getCategoryName() { return categoryName; }
    public String getCategoryCode() { return categoryCode; }
}