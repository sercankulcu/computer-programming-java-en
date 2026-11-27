/*
 * do-while: the body runs at least once, the condition is checked at the end (Slides 10-11, Practice Question 15).
 * The menu choices are read from a fixed string instead of the keyboard: 1, 1, 0.
 * Expected output: "Hello!" twice, "Goodbye"; then "5 | 6 5"
 */
import java.util.Scanner;

public class DoWhileLoop {

    public static void main(String[] args) {
        Scanner in = new Scanner("1 1 0");   // instead of new Scanner(System.in)
        int choice;
        do {
            System.out.print("Choice (1/0): ");
            choice = in.nextInt();
            System.out.println(choice);          // to show the input on screen
            if (choice == 1)
                System.out.println("Hello!");
        } while (choice != 0);
        System.out.println("Goodbye");
        in.close();

        // Question 15: even if the condition is false at the start, do-while runs once
        int n = 5;
        do {
            System.out.print(n + " ");
            n++;
        } while (n < 3);

        int m = 5;
        while (m < 3) {
            System.out.print(m + " ");
            m++;
        }
        System.out.println("| " + n + " " + m);  // 5 | 6 5
    }
}

/* Expected output:
Choice (1/0): 1
Hello!
Choice (1/0): 1
Hello!
Choice (1/0): 0
Goodbye
5 | 6 5
*/
