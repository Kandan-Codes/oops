package module2;

import java.time.LocalDate;

public abstract class Reservation {

    private String reservationID;
    private String customerName;
    private LocalDate reservedDate;

    public Reservation(String reservationID, String customerName, LocalDate reservedDate) {
        this.reservationID = reservationID;
        this.customerName = customerName;
        this.reservedDate = reservedDate;
    }

    public String getReservationID() {
        return reservationID;
    }

    public void setReservationID(String reservationID) {
        this.reservationID = reservationID;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getReservedDate() {
        return reservedDate;
    }

    public void setReservedDate(LocalDate reservedDate) {
        this.reservedDate = reservedDate;
    }

    public abstract void modifyReservation(int undateValue);

    public void reservationStatus() {
        System.out.println("---------------------------------------");
        System.out.println("Reservation ID: " + this.reservationID);
        System.out.println("Customer Name: " + this.customerName);
        System.out.println("Reserved Date: " + this.reservedDate);
    }
}
