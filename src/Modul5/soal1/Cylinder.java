package Modul5.soal1;

public class Cylinder extends Shape {
    private double radius;
    private double height;

    public Cylinder(double r, double h) {
        super("Cylinder");
        this.radius = r;
        this.height = h;
    }

    @Override
    public double area() {
        // Mengikuti rumus mutlak dari modul praktikum
        return Math.PI * Math.pow(this.radius, 2) * this.height;
    }

    @Override
    public String toString() {
        return super.toString() + " with radius " + this.radius + " and height " + this.height;
    }
}