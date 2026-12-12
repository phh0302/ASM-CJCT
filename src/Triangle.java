/**
 * Triangle class for the Triangle information calculator program.
 */
public class Triangle {
    // 1a. Fields
    private double side1;
    private double side2;
    private double side3;

    // 1b. Constructor with default values (a valid 1-1-1 equilateral triangle)
    public Triangle() {
        this.side1 = 1.0;
        this.side2 = 1.0;
        this.side3 = 1.0;
    }

    // Constructor with parameters: every side must be > 0 and the 3 sides must form a triangle
    public Triangle(double side1, double side2, double side3) {
        setSide1(side1);
        setSide2(side2);
        setSide3(side3);
        if (!isValidTriangle()) {
            throw new IllegalArgumentException(
                    "These 3 sides cannot form a triangle (sum of any 2 sides must be greater than the third).");
        }
    }

    // 1c. Getters and setters (side length cannot be negative or zero)
    public double getSide1() {
        return side1;
    }

    public void setSide1(double side1) {
        this.side1 = checkSide(side1, "Side 1");
    }

    public double getSide2() {
        return side2;
    }

    public void setSide2(double side2) {
        this.side2 = checkSide(side2, "Side 2");
    }

    public double getSide3() {
        return side3;
    }

    public void setSide3(double side3) {
        this.side3 = checkSide(side3, "Side 3");
    }

    private static double checkSide(double value, String name) {
        if (Double.isNaN(value) || Double.isInfinite(value) || value <= 0) {
            throw new IllegalArgumentException(name + " must be greater than 0 (cannot be negative).");
        }
        return value;
    }

    // Triangle inequality: sum of any 2 sides must be greater than the remaining side
    public boolean isValidTriangle() {
        return side1 + side2 > side3
                && side1 + side3 > side2
                && side2 + side3 > side1;
    }

    // 1d. Perimeter = side1 + side2 + side3
    public double calculatePerimeter() {
        return side1 + side2 + side3;
    }

    // Radius of the inscribed circle: r = HeronArea / s   (s = half the perimeter)
    public double calculateInradius() {
        double s = calculatePerimeter() / 2;
        double heronArea = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
        return heronArea / s;
    }

    // 1e. Area from Heron's formula via the inscribed circle: area = r * s
    //     (returns 0 if the sides do not form a valid triangle)
    public double calculateArea() {
        if (!isValidTriangle()) {
            return 0;
        }
        double s = calculatePerimeter() / 2;
        double r = calculateInradius();
        return r * s;
    }

    public void displayInfo() {
        System.out.println("========== TRIANGLE INFORMATION ==========");
        System.out.printf("Sides            : %.2f, %.2f, %.2f%n", side1, side2, side3);
        System.out.printf("Perimeter        : %.2f%n", calculatePerimeter());
        System.out.printf("Inscribed radius : %.2f%n", calculateInradius());
        System.out.printf("Area             : %.2f%n", calculateArea());
        System.out.println("==========================================");
    }
}
