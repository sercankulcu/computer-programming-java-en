/*
 * Decisions with logical operators and De Morgan's laws (Slides 17-19).
 * !(age >= 18 && hasDoc) and (age < 18 || !hasDoc) give the same result for every input.
 * Expected output: for (20,true) "Application accepted"; in the De Morgan table the two columns are always equal.
 */
import java.util.Scanner;

public class LogicalOperators {

    public static void main(String[] args) {
        Scanner in = new Scanner("20 true");   // instead of new Scanner(System.in)
        int age = in.nextInt();
        boolean hasDoc = in.nextBoolean();
        in.close();

        boolean eligible = age >= 18 && hasDoc;
        if (eligible) {
            System.out.println("Application accepted");
        }

        // De Morgan: both forms give the same result in every case
        int[] ages = {20, 20, 16, 16};
        boolean[] docs = {true, false, true, false};
        for (int k = 0; k < 4; k++) {
            age = ages[k];
            hasDoc = docs[k];
            boolean reject1 = !(age >= 18 && hasDoc);
            boolean reject2 = age < 18 || !hasDoc;
            System.out.println("age=" + age + " hasDoc=" + hasDoc
                    + " -> " + reject1 + " " + reject2);
        }
    }
}

/* Expected output:
Application accepted
age=20 hasDoc=true -> false false
age=20 hasDoc=false -> true true
age=16 hasDoc=true -> true true
age=16 hasDoc=false -> true true
*/
