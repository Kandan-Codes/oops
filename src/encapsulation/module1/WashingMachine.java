package encapsulation.module1;

public class WashingMachine extends ElectronicsProduct {

    private int productWarranty;

    public WashingMachine(String productID, String productName, float productPrice, int productWarranty) {
        super(productID, productName, productPrice);
        this.productWarranty = productWarranty;
    }

    public int getProductWarranty() {
        return this.productWarranty;
    }

    public void extendWarranty(int extendYears) {
        this.productWarranty += extendYears;
    }

}