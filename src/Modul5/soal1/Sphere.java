package Modul5.soal1;

public class Sphere extends Shape {
    private double radius;

    public Sphere(double r) {
        super("Sphere");
        this.radius = r;
    }

    @Override
    public double area() {
        // Menggunakan Math.pow sebagai variasi dari radius * radius
        return 4 * Math.PI * Math.pow(this.radius, 2);
    }

    @Override
    public String toString() {
        return super.toString() + " of radius " + this.radius;
    }
}