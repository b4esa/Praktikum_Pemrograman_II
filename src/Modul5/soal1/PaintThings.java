package Modul5.soal1;

import java.text.DecimalFormat;

public class PaintThings {
    public static void main(String[] args) {
        final double COVERAGE = 350;
        Paint paint = new Paint(COVERAGE);

        Rectangle deck = new Rectangle(20, 30);
        Sphere bigBall = new Sphere(15);
        Cylinder tank = new Cylinder(10, 30);

        double deckAmt = paint.amount(deck);
        double ballAmt = paint.amount(bigBall);
        double tankAmt = paint.amount(tank);

        DecimalFormat formatter = new DecimalFormat("0.#");

        System.out.println("\nNumber of gallons of paint needed...");

        System.out.println("Deck " + formatter.format(deckAmt));
        System.out.println("Big Ball " + formatter.format(ballAmt));
        System.out.println("Tank " + formatter.format(tankAmt));
    }
}