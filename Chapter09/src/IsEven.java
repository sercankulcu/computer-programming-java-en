/*
 * A method that returns boolean: isEven is used directly in a condition (Slides 30-31, Practice Question 29).
 * Expected output: "odd" (for 7), then the odd numbers 1..10 divisible by 3: "3 9"
 */
public class IsEven {

    static boolean isEven(int num) {
        return num % 2 == 0;
    }

    public static void main(String[] args) {
        if (isEven(7)) System.out.println("even");
        else System.out.println("odd");

        // Question 29
        for (int i = 1; i <= 10; i++) {
            if (!isEven(i) && i % 3 == 0)
                System.out.print(i + " ");
        }
        System.out.println();
    }
}

/* Expected output:
odd
3 9
*/
