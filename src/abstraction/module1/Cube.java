package abstraction.module1;

public class Cube extends Shape3D {
    private double side;
    public Cube(double side) {
        this.side = side;
    }
    @Override
    public double calculateVolume() {
        return Math.pow(this.side, 3);
    }

    @Override
    public double calculateSurfaceArea() {
        return 6 * Math.pow(this.side, 2);
    }
}
