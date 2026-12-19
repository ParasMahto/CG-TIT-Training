import java.util.*;
public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation");
            return;
        }

        double d = b * b - 4 * a * c;

        System.out.printf("Discriminant: "+d);

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println(" Nature: Two Real Roots");
            System.out.printf(" Root 1: "+root1 +"| "+ "Root 2: " +root2);
        }
        else if (d == 0) {
            double root = -b / (2 * a);

            System.out.println(" Nature: One Repeated Real Root");
            System.out.printf("Root: "+root);
        }
        else {
            System.out.println(" Nature: Complex (No Real Roots)");
        }

    }
}
