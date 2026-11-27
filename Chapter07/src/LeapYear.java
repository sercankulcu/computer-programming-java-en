/*
 * Leap year: years divisible by 4 but not by 100, or divisible by 400 (Slide 33).
 * Inputs are read from a fixed string.
 * Expected output: 2024 leap, 1900 not, 2000 leap, 2023 not
 */
import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {
        Scanner in = new Scanner("2024 1900 2000 2023");   // instead of new Scanner(System.in)
        while (in.hasNextInt()) {
            int year = in.nextInt();
            boolean leap =
                (year % 4 == 0 && year % 100 != 0)
                || year % 400 == 0;
            if (leap)
                System.out.println(year + " is a leap year");
            else
                System.out.println(year + " is not a leap year");
        }
        in.close();
    }
}

/* Expected output:
2024 is a leap year
1900 is not a leap year
2000 is a leap year
2023 is not a leap year
*/
