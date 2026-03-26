package encapsulation.module1;

public class ElectronicsProduct {

    private String productID;
    private String productName;
    private double productPrice;

    public ElectronicsProduct(String productID, String productName, double productPrice) {
        this.productID = productID;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    public double getFinalPrice() {
        return this.productPrice;
    }

    public String getProductID() {
        return this.productID;
    }

    public String getProductName() {
        return this.productName;
    }

    public double getProductPrice() {
        return this.productPrice;
    }

    public void applyDiscount(double discountPercentage) {
         double discountAmount = (productPrice * discountPercentage) / 100;
         this.productPrice = productPrice - discountAmount;
    }
}

