package inheritance.module1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        OnlineOrder order = new OnlineOrder("1234", "Manikandan", LocalDate.now(), "Karaikudi", 5);
        order.orderDetails();

        int deliveryTime = order.calculateDeliveryTime();
        System.out.println(order.getOrderID() + " will deliver on " + deliveryTime + " days");

        order.orderDetails();
        order.updateDeliveryStatus("Delivered");
    }
}
