/*
 * A calculator with switch: an arrow-form switch statement on a String
 * (Slide 36, Practice Question 30). If nothing matches, default runs.
 * Expected output: 12.0, 2.0, 35.0, 3.5, Error!, Invalid (for 9 % 4)
 */
import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {
        // each entry: x op y   (instead of new Scanner(System.in))
        Scanner in = new Scanner("7 + 5  7 - 5  7 * 5  7 / 2  7 / 0  9 % 4");
        while (in.hasNext()) {
            double x = in.nextDouble();
            String op = in.next();
            double y = in.nextDouble();
            System.out.print(x + " " + op + " " + y + " = ");
            switch (op) {
                case "+" -> System.out.println(x + y);
                case "-" -> System.out.println(x - y);
                case "*" -> System.out.println(x * y);
                case "/" -> {
                    if (y == 0) System.out.println("Error!");
                    else System.out.println(x / y);
                }
                default -> System.out.println("Invalid");
            }
        }
        in.close();
    }
}

/* Expected output:
7.0 + 5.0 = 12.0
7.0 - 5.0 = 2.0
7.0 * 5.0 = 35.0
7.0 / 2.0 = 3.5
7.0 / 0.0 = Error!
9.0 % 4.0 = Invalid
*/
