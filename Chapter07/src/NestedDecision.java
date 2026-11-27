/*
 * Nested decisions: if the outer if is true, the inner if is checked (Slide 14, Practice Question 16).
 * Inputs are read from a fixed string: (20, true), (20, false), (16, true).
 * Expected output: Can drive / Get a license first / Too young
 *                  and for the cinema Enter / Buy a ticket / Come with a parent
 */
import java.util.Scanner;

public class NestedDecision {

    public static void main(String[] args) {
        Scanner in = new Scanner("20 true 20 false 16 true");

        for (int round = 0; round < 3; round++) {
            int age = in.nextInt();
            boolean license = in.nextBoolean();
            System.out.print("age=" + age + ", license=" + license + " -> ");
            if (age >= 18) {
                if (license)
                    System.out.println("Can drive");
                else
                    System.out.println("Get a license first");
            } else {
                System.out.println("Too young");
            }
        }
        in.close();

        // Question 16: cinema entry
        int[] ages = {20, 20, 15};
        boolean[] tickets = {true, false, true};
        for (int k = 0; k < 3; k++) {
            int age = ages[k];
            boolean ticket = tickets[k];
            if (age >= 18) {
                if (ticket)
                    System.out.println("Enter");
                else
                    System.out.println("Buy a ticket");
            } else {
                System.out.println("Come with a parent");
            }
        }
    }
}

/* Expected output:
age=20, license=true -> Can drive
age=20, license=false -> Get a license first
age=16, license=true -> Too young
Enter
Buy a ticket
Come with a parent
*/
