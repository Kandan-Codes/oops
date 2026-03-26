package abstraction.module1;

public class Main {
    public static void main(String[] args) {

        Shape3D sphere = new Sphere(3.2);
        System.out.println("Sphere volume: " + sphere.computeVolume());
        System.out.println("Sphere surface area: " + sphere.computeSurfaceArea());

        Shape3D cube = new Cube(5);
        System.out.println("Cube volume: " + cube.computeVolume());
        System.out.println("Cube surface area: " + cube.computeSurfaceArea());

    }
}
