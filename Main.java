import java.util.Scanner;

abstract class Shape {
    abstract double getArea();
}

class Circle extends Shape {
    private double r; // радіус

    public Circle(double r) {
        this.r = r;
    }

    @Override
    double getArea() {
        return Math.PI * r * r;
    }

    public double getCircumference() {
        return 2 * Math.PI * r;
    }

    public double getDiameter() {
        return 2 * r;
    }

    @Override
    public String toString() {
        return String.format("Circle{r=%.3f}", r);
    }
}

class Ellipse extends Shape {
    private double a;
    private double b;
    public Ellipse(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    double getArea() {
        return Math.PI * a * b;
    }

    public double getEccentricity() {
        if (a == 0) return 0;
        return Math.sqrt(1 - (b * b) / (a * a));
    }

    public double getPerimeterApprox() {
        double h = Math.pow((a - b), 2) / Math.pow((a + b), 2);
        return Math.PI * (a + b) * (1 + (3 * h) / (10 + Math.sqrt(4 - 3 * h)));
    }

    @Override
    public String toString() {
        return String.format("Ellipse{a=%.3f, b=%.3f}", a, b);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Shape shape;

        System.out.println("=== Варіант 6: Абстрактний клас (Circle та Ellipse) ===");

        System.out.print("\nВведіть радіус кола: ");
        double r = readPositive(scan);
        Circle circle = new Circle(r);
        shape = circle;

        System.out.printf("%s%n", circle);
        System.out.printf("Площа кола = %.4f%n", shape.getArea());
        System.out.printf("Довжина кола = %.4f%n", circle.getCircumference());
        System.out.printf("Діаметр кола = %.4f%n", circle.getDiameter());

        System.out.print("\nВведіть велику піввісь еліпса (a): ");
        double a = readPositive(scan);
        System.out.print("Введіть малу піввісь еліпса (b): ");
        double b = readPositive(scan);
        Ellipse ellipse = new Ellipse(a, b);
        shape = ellipse;

        System.out.printf("%s%n", ellipse);
        System.out.printf("Площа еліпса = %.4f%n", shape.getArea());
        System.out.printf("Ексцентриситет = %.4f%n", ellipse.getEccentricity());
        System.out.printf("Периметр (наближено) = %.4f%n", ellipse.getPerimeterApprox());

        scan.close();
    }

    private static double readPositive(Scanner scan) {
        double v;
        while (true) {
            try {
                v = Double.parseDouble(scan.next());
                if (v > 0) return v;
                System.out.print("Введіть число > 0: ");
            } catch (NumberFormatException e) {
                System.out.print("Невірний формат, спробуйте ще раз: ");
            }
        }
    }
}
