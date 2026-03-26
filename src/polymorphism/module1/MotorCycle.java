package polymorphism.module1;

public class MotorCycle extends Vehicle {

    private int numberOfWheels;

    public MotorCycle(String vehicleBrand, String vehicleModel, long vehiclePrice, int numberOfWheels) {
        super(vehicleBrand, vehicleModel, vehiclePrice);
        this.numberOfWheels = numberOfWheels;
    }

    public int getNumberOfWheels() {
        return numberOfWheels;
    }

    public void setNumberOfWheels(int numberOfWheels) {
        this.numberOfWheels = numberOfWheels;
    }

    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine was started with help of keys and petrol....");
    }

    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine was stopped after key taken from the motorcycle...");
    }

    public void drive() {
        System.out.println("Motor cycle was driving....");
    }

    @Override
    public void vehicleInfo() {
        super.vehicleInfo();
        System.out.println("Vehicle Number of Wheels: " + this.numberOfWheels);
        System.out.println("------------------------------------------------");
    }


}
