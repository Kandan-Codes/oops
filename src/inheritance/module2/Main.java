package module2;

import javax.smartcardio.ResponseAPDU;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        Reservation mumbai = new ResortReservation("8934", "Naveen", LocalDate.now(), 10);
        mumbai.reservationStatus();

        mumbai.modifyReservation(12);
        mumbai.reservationStatus();

        Reservation chennai = new RailwayReservation("1234", "Sathish", LocalDate.now(), 56);
        chennai.reservationStatus();

        chennai.modifyReservation(23);
        chennai.reservationStatus();
    }
}
