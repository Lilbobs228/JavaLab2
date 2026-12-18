package model;
public class UserVan extends Van {
    public UserVan(String model, double basePrice, String size) {
        super(model, basePrice, size);
    }

    public UserVan(String model, double basePrice) {
        super(model, basePrice);
    }

    @Override
    public double calculateBillingPrice() {
        return calculateBaseRentalPrice();
    }
}
