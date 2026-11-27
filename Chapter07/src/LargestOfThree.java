/*
 * The largest of three numbers: the first is the candidate, then two independent ifs update it (Slide 35).
 * Practice Question 34: the smallest by the same method; equal values cause no problem.
 * Expected output: "Max: 9", "Min: 2"
 */
import java.util.Scanner;

public class LargestOfThree {

    public static void main(String[] args) {
        Scanner in = new Scanner("4 9 7");   // instead of new Scanner(System.in)
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        in.close();

        int max = a;
        if (b > max)
            max = b;
        if (c > max)
            max = c;
        System.out.println("Max: " + max);

        // Question 34: the smallest
        a = 6; b = 2; c = 2;
        int min = a;
        if (b < min)
            min = b;
        if (c < min)
            min = c;
        System.out.println("Min: " + min);
    }
}

/* Expected output:
Max: 9
Min: 2
*/
