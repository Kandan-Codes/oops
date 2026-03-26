package polymorphism.module1;

public class Main {

    public static void main(String[] args) {

        Vehicle maruthi = new Car("Maruthi", "M1234", 700000, 5);
        maruthi.startEngine();
        maruthi.stopEngine();
        maruthi.vehicleInfo();

        Vehicle bullet = new MotorCycle("Royal Enfield", "Royal89", 300000, 2);
        bullet.startEngine();
        bullet.stopEngine();
        bullet.vehicleInfo();

    }

}
