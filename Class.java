import java.util.Scanner;

interface IShape {
    double getArea();
}

class CircleInt implements IShape {
    private double r;

    public CircleInt(double r) {
        this.r = r;
    }

    @Override
    public double getArea() {
        return Math.PI * r * r;
    }

    // Додаткові методи
    public double getCircumference() {
        return 2 * Math.PI * r;
    }

    public double getDiameter() {
        return 2 * r;
    }

    @Override
    public String toString() {
        return String.format("CircleInt{r=%.3f}", r);
    }
}

class EllipseInt implements IShape {
    private double a, b;

    public EllipseInt(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double getArea() {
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
        return String.format("EllipseInt{a=%.3f, b=%.3f}", a, b);
    }
}

public class Class {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        IShape shape;

        System.out.println("=== Варіант 6: Інтерфейс (CircleInt та EllipseInt) ===");

        System.out.print("\nВведіть радіус кола: ");
        double r = readPositive(scan);
        CircleInt c = new CircleInt(r);
        shape = c;
        System.out.printf("%s%n", c);
        System.out.printf("Площа = %.4f%n", shape.getArea());
        System.out.printf("Довжина кола = %.4f%n", c.getCircumference());
        System.out.printf("Діаметр = %.4f%n", c.getDiameter());

        System.out.print("\nВведіть велику піввісь еліпса (a): ");
        double a = readPositive(scan);
        System.out.print("Введіть малу піввісь еліпса (b): ");
        double b = readPositive(scan);

        EllipseInt e = new EllipseInt(a, b);
        shape = e;
        System.out.printf("%s%n", e);
        System.out.printf("Площа = %.4f%n", shape.getArea());
        System.out.printf("Ексцентриситет = %.4f%n", e.getEccentricity());
        System.out.printf("Периметр (наближено) = %.4f%n", e.getPerimeterApprox());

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
