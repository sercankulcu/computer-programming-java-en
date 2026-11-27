/*
 * Loops with a product accumulator (Algorithms Study Questions 7 and 8,
 * Flowcharts Study Questions 17).
 * Expected: "6 30 120 360", "6 36 216", "7 42 210 840".
 */
public class DecreasingProduct {
    public static void main(String[] args) {
        // Question 7: number falls from 6 to 3; the print comes after the multiplication
        int result = 1;
        int number = 6;
        while (number > 2) {
            result = result * number;
            number = number - 1;
            System.out.print(result + " ");
        }
        System.out.println();

        // Question 8: the factor is not i, it is always counter = 6
        result = 1;
        int counter = 6;
        for (int i = 3; i < counter; i++) {
            result = result * counter;
            System.out.print(result + " ");
        }
        System.out.println();

        // Flowcharts Question 17: result = 1, number = 7, while number > 3
        result = 1;
        number = 7;
        while (number > 3) {
            result = result * number;
            number = number - 1;
            System.out.print(result + " ");
        }
        System.out.println();
    }
}

/* Expected output:
6 30 120 360
6 36 216
7 42 210 840
*/
