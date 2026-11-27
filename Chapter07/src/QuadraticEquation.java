/*
 * The quadratic equation: three cases by the discriminant d = b*b - 4ac
 * (Slide 34, Practice Question 35). The coefficients are read from a fixed string.
 * Expected output: (1,-5,6) -> 3.0 and 2.0; (1,2,1) -> -1.0; (1,0,1) -> No real roots
 */
import java.util.Scanner;

public class QuadraticEquation {

    public static void main(String[] args) {
        Scanner in = new Scanner("1 -5 6  1 2 1  1 0 1");   // instead of new Scanner(System.in)
        for (int round = 0; round < 3; round++) {
            double a = in.nextDouble();
            double b = in.nextDouble();
            double c = in.nextDouble();
            System.out.print("a=" + a + " b=" + b + " c=" + c + " -> ");
            double d = b * b - 4 * a * c;
            if (d > 0) {
                double x1 = (-b + Math.sqrt(d)) / (2 * a);
                double x2 = (-b - Math.sqrt(d)) / (2 * a);
                System.out.println(x1 + " and " + x2);
            } else if (d == 0) {
                System.out.println(-b / (2 * a));
            } else {
                System.out.println("No real roots");
            }
        }
        in.close();
    }
}

/* Expected output:
a=1.0 b=-5.0 c=6.0 -> 3.0 and 2.0
a=1.0 b=2.0 c=1.0 -> -1.0
a=1.0 b=0.0 c=1.0 -> No real roots
*/
