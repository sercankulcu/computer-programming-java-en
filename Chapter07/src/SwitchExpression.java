/*
 * The switch expression (arrow -> form) produces a value; several labels are separated by commas
 * (Slides 24-25, Practice Question 28). The arrow form has no fall-through.
 * Expected output: 1 Winter, 4 Spring, 7 Summer, 10 Autumn, 13 Invalid
 */
import java.util.Scanner;

public class SwitchExpression {

    public static void main(String[] args) {
        Scanner in = new Scanner("1 4 7 10 13");   // instead of new Scanner(System.in)
        while (in.hasNextInt()) {
            int month = in.nextInt();
            String season = switch (month) {
                case 12, 1, 2 -> "Winter";
                case 3, 4, 5 -> "Spring";
                case 6, 7, 8 -> "Summer";
                case 9, 10, 11 -> "Autumn";
                default -> "Invalid";
            };
            System.out.println(month + " " + season);
        }
        in.close();
    }
}

/* Expected output:
1 Winter
4 Spring
7 Summer
10 Autumn
13 Invalid
*/
