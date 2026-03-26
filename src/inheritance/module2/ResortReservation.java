package module2;

import java.time.LocalDate;

public class ResortReservation extends Reservation {

    private int roomNumber;

    public ResortReservation(String reservationID, String customerName, LocalDate reservedDate, int roomNumber) {
        super(reservationID, customerName, reservedDate);
        this.roomNumber = roomNumber;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public void modifyReservation(int newRoomNumber) {
        this.roomNumber = newRoomNumber;
        System.out.println("Room number was updated successfully!");
    }

    public void reservationStatus() {
        super.reservationStatus();
        System.out.println("Room Number: " + this.roomNumber);
        System.out.println("-----------------------------------");
    }
}
