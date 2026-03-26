package polymorphism.module1;

public class Car extends Vehicle {

    private int numberOfSeats;

    public Car(String vehicleBrand, String vehicleModel, long vehiclePrice, int numberOfSeats) {
        super(vehicleBrand, vehicleModel, vehiclePrice);
        this.numberOfSeats = numberOfSeats;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    @Override
    public void startEngine() {
        System.out.println("Car was started after inserting key with help of petrol or diesel and engine was started....");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car was stopped after off the car key and engine was stopped...");
    }

    public void drive() {
        System.out.println("Repairing a car...");
    }

    @Override
    public void vehicleInfo() {
        super.vehicleInfo();
        System.out.println("Vehicle Number of Seats: " + this.numberOfSeats);
        System.out.println("-----------------------------------------------");
    }
}
