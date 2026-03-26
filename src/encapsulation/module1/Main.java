package encapsulation.module1;

public class Main {
    public static void main(String[] args) {

        WashingMachine washingMachine = new WashingMachine("p231", "Samsung Front Load", 45000, 1);
        productInfo(washingMachine);
        System.out.println("Product Warranty: " + washingMachine.getProductWarranty());
        washingMachine.extendWarranty(6);
        System.out.println("Product Warranty after extension: " + washingMachine.getProductWarranty());
        System.out.println("------------------------------------------------------------");

    }

    private static void productInfo(ElectronicsProduct electronicsProduct) {
        System.out.println("------------------------------------------------------------");
        System.out.println("Product ID: " + electronicsProduct.getProductID());
        System.out.println("Product Name: " + electronicsProduct.getProductName());
        System.out.println("Product Price: " + electronicsProduct.getProductPrice());
        System.out.println("Product discount percentage: " + 20);
        electronicsProduct.applyDiscount(20);
        System.out.println("Product Final Price: " + electronicsProduct.getFinalPrice());
    }
}
