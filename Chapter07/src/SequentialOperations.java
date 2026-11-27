/*
 * Sequential operations: statements run from top to bottom, once each (Slides 4-5).
 * Practice Question 7: in integer division the order of operations changes the result.
 * Expected output: 20.0 and "10 9"
 */
public class SequentialOperations {

    public static void main(String[] args) {
        double base = 8;
        double height = 5;
        double area = base * height / 2;
        System.out.println(area);                          // 20.0

        // Question 7: the same formula with int, in a different order
        int b = 7, h = 3;
        System.out.println(b * h / 2 + " " + b / 2 * h);   // 10 9  (21/2=10, 3*3=9)
    }
}

/* Expected output:
20.0
10 9
*/
