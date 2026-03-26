package encapsulation.module2;

public class Main {
    public static void main(String[] args) {

        Smartphone oppo = new Smartphone("Oppo", "Oppo A54", 15000);
        productInfo(oppo);

        Smartphone iPhone = new Smartphone("IPhone", "IPhone 14+", 80000);
        productInfo(iPhone);

    }

    public static void productInfo(Smartphone phone) {
        System.out.println("-------------------------------------------------------");
        System.out.println("Phone Brand: " + phone.getMobileBrand());
        System.out.println("Phone Model: " + phone.getMobileModel());
        System.out.println("Phone Storage capacity: " + phone.getStorageCapacity());
        System.out.println("-------------------------------------------------------");
    }
}
