package polymorphism.module1;

public abstract class Vehicle {

    private String vehicleBrand;
    private String vehicleModel;
    private long vehiclePrice;

    public Vehicle(String vehicleBrand, String vehicleModel, long vehiclePrice) {
        this.vehicleBrand = vehicleBrand;
        this.vehicleModel = vehicleModel;
        this.vehiclePrice = vehiclePrice;
    }

    public String getVehicleBrand() {
        return vehicleBrand;
    }

    public void setVehicleBrand(String vehicleBrand) {
        this.vehicleBrand = vehicleBrand;
    }

    public String getVehicleModel() {
        return vehicleModel;
    }

    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }

    public long getVehiclePrice() {
        return vehiclePrice;
    }

    public void setVehiclePrice(long vehiclePrice) {
        this.vehiclePrice = vehiclePrice;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public abstract void drive();

    public void vehicleInfo() {
        System.out.println("---------------------------------");
        System.out.println("Vehicle Brand: " + this.vehicleBrand);
        System.out.println("Vehicle Model: " + this.vehicleModel);
        System.out.println("Vehicle Price: " + this.vehiclePrice);
    }
}
