/*
 * The while loop: the condition is checked at the start of every round (Slides 8-9, Practice Questions 9-12).
 * The product accumulator starts at 1.
 * Expected output: 120, "2345", "012", "6 30 120 360", "7 42 210 840"
 */
public class WhileLoop {

    public static void main(String[] args) {
        int num = 5;
        int factorial = 1;
        while (num > 1) {
            factorial *= num;
            num--;
        }
        System.out.println(factorial);           // 120

        // Question 9
        int i = 2;
        while (i <= 5) {
            System.out.print(i);
            i++;
        }
        System.out.println();                    // 2345

        // Question 10
        i = 0;
        while (i < 3) {
            System.out.print(i);
            i++;
        }
        System.out.println();                    // 012

        // Question 11: while (num > 2)
        int result = 1;
        num = 6;
        while (num > 2) {
            result *= num;
            num--;
            System.out.print(result + " ");
        }
        System.out.println();                    // 6 30 120 360

        // Question 12: while (num > 3)
        result = 1;
        num = 7;
        while (num > 3) {
            result *= num;
            num--;
            System.out.print(result + " ");
        }
        System.out.println();                    // 7 42 210 840
    }
}

/* Expected output:
120
2345
012
6 30 120 360
7 42 210 840
*/
