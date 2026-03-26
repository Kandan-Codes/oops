package inheritance.module1;

import java.time.LocalDate;

public class CustomerOrder {

    private String orderID;
    private String customerName;
    private LocalDate orderDate;

    public CustomerOrder(String orderID, String customerName, LocalDate orderDate) {
        this.orderID = orderID;
        this.customerName = customerName;
        this.orderDate = orderDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDate orderDate) {
        this.orderDate = orderDate;
    }

    public String getOrderID() {
        return orderID;
    }

    public void setOrderID(String orderID) {
        this.orderID = orderID;
    }

    public void orderDetails() {
        System.out.println("---------------------------------------");
        System.out.println("Order ID: " + this.orderID);
        System.out.println("Customer Name: " + this.customerName);
        System.out.println("Ordered Date: " + this.orderDate);
    }
}
