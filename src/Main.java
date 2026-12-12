import java.util.Scanner;

/**
 * 2. Testing program for the Triangle class.
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Triangle triangle = new Triangle(); // starts with default values

        System.out.println("===== ENTER THE 3 SIDES OF THE TRIANGLE =====");

        while (true) {
            readSide(triangle, 1);
            readSide(triangle, 2);
            readSide(triangle, 3);

            if (triangle.isValidTriangle()) {
                break;
            }
            System.out.println("  Error: these 3 sides cannot form a triangle");
            System.out.println("  (the sum of any 2 sides must be greater than the remaining side). Please enter again.");
        }

        System.out.println();
        System.out.printf("Perimeter : %.2f%n", triangle.calculatePerimeter());
        System.out.printf("Area      : %.2f%n", triangle.calculateArea());
        System.out.println();
        triangle.displayInfo();
        sc.close();
    }

    // Reads one side and passes it to the setter; asks again if the setter rejects it
    private static void readSide(Triangle triangle, int index) {
        while (true) {
            double value = readDouble("Enter side " + index + ": ");
            try {
                if (index == 1) triangle.setSide1(value);
                else if (index == 2) triangle.setSide2(value);
                else triangle.setSide3(value);
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("  Error: please enter a number.");
            }
        }
    }
}
