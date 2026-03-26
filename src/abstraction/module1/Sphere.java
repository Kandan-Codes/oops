package abstraction.module1;

public class Sphere extends Shape3D {
    private double radius;
    public Sphere(double radius) {
        this.radius = radius;
    }

    public double computeVolume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(this.radius, 3);
    }

    public double computeSurfaceArea() {
        return 4 * Math.PI * Math.pow(this.radius, 2);
    }
}
