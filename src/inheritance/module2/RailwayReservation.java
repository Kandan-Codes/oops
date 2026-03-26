package module2;

import java.time.LocalDate;

public class RailwayReservation extends Reservation {

    private int seatNumber;

    public RailwayReservation(String reservationID, String customerName, LocalDate reservedDate, int seatNumber) {
        super(reservationID, customerName, reservedDate);
        this.seatNumber = seatNumber;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }


    public void modifyReservation(int newSeatNumber) {
        this.seatNumber = newSeatNumber;
        System.out.println("Seat number was updated successfully!");
    }

    public void reservationStatus() {
        super.reservationStatus();
        System.out.println("Seat number: " + this.seatNumber);
        System.out.println("---------------------------------------");
    }

}
