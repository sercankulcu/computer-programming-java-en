/*
 * Celsius -> Fahrenheit (Variables: "Celsius to Fahrenheit: 100, 37, -40").
 * Inputs are read from a fixed string instead of the keyboard. Expected: "100.0 C = 212.0 F",
 * "37.0 C = 98.6 F", "-40.0 C = -40.0 F". Writing 9 / 5 * c would give 9 / 5 = 1.
 */
import java.util.Scanner;

public class CelsiusFahrenheit {
    public static void main(String[] args) {
        Scanner in = new Scanner("100 37 -40");
        for (int k = 0; k < 3; k++) {
            double c = in.nextDouble();
            double f = c * 9 / 5 + 32;
            System.out.printf("%.1f C = %.1f F%n", c, f);
        }
        double c = 100;
        System.out.println("Wrong 9 / 5 * c + 32: " + (9 / 5 * c + 32));   // 132.0
    }
}

/* Expected output:
100.0 C = 212.0 F
37.0 C = 98.6 F
-40.0 C = -40.0 F
Wrong 9 / 5 * c + 32: 132.0
*/
