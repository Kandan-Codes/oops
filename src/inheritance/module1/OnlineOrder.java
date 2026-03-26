package inheritance.module1;

import java.time.LocalDate;

public class OnlineOrder extends CustomerOrder {

    private String deliveryAddress;
    private int trackingNumber;

    public OnlineOrder(String orderID, String customerName, LocalDate orderDate, String deliveryAddress, int trackingNumber) {
        super(orderID, customerName, orderDate);
        this.deliveryAddress = deliveryAddress;
        this.trackingNumber = trackingNumber;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public int getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(int trackingNumber) {
        this.trackingNumber = trackingNumber;
    }

    public int calculateDeliveryTime() {
        return (deliveryAddress.length() & 1) == 0 ? 3 : 2;
    }

    public void updateDeliveryStatus(String status) {
        System.out.println(getOrderID() + " is delivered in address of " + deliveryAddress + " location");
    }

    public void orderDetails() {
        super.orderDetails();
        System.out.println("Order delivery address: " + this.deliveryAddress);
        System.out.println("order tracking number: " + this.trackingNumber);
        System.out.println("------------------------------------------------");
    }

}
