/*
 * From problem to program: area and perimeter of a rectangle (Introduction to Programming: "Tracing an
 * Algorithm: Rectangle Area"; Study Questions 13 and 14). (3, 4) -> Area: 12, Perimeter: 14;
 * (-2, 4) and (0, 5) -> Invalid size; (5, 2) -> Area: 10, Perimeter: 14. The inputs are read from a fixed string.
 */
import java.util.Scanner;

public class RectangleArea {
    public static void main(String[] args) {
        Scanner in = new Scanner("3 4  -2 4  0 5  5 2");
        for (int run = 1; run <= 4; run++) {
            int width = in.nextInt();     // read width
            int height = in.nextInt();    // read height
            System.out.println("width = " + width + ", height = " + height);
            if (width > 0 && height > 0) {
                int area = width * height;
                int perimeter = 2 * (width + height);
                System.out.println("Area: " + area);
                System.out.println("Perimeter: " + perimeter);
            } else {
                System.out.println("Invalid size");
            }
        }
    }
}

/* Expected output:
width = 3, height = 4
Area: 12
Perimeter: 14
width = -2, height = 4
Invalid size
width = 0, height = 5
Invalid size
width = 5, height = 2
Area: 10
Perimeter: 14
*/
