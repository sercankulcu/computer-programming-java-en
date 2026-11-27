/*
 * Input with Scanner and the end-of-line trap (Variables: "Input with Scanner", "When the End of Line Is Not
 * Consumed"; Practice Questions 33). A fixed string ("20\nAda Yilmaz\n") is read instead of the keyboard.
 * Expected: if nextLine consumes the end of line, name = [Ada Yilmaz]; if not, name = [] (empty string).
 */
import java.util.Scanner;

public class ScannerInput {
    public static void main(String[] args) {
        // In a real program: Scanner in = new Scanner(System.in);
        Scanner in = new Scanner("20\nAda Yilmaz\n");
        System.out.print("Age: ");
        int age = in.nextInt();
        in.nextLine(); // consume the end of line
        System.out.print("Name: ");
        String name = in.nextLine();
        System.out.println();
        System.out.println("age = " + age + ", name = [" + name + "]");

        // When the end of line is not consumed
        in = new Scanner("20\nAda Yilmaz\n");
        System.out.print("Age: ");
        age = in.nextInt();
        System.out.print("Name: ");
        name = in.nextLine();      // reads up to the end of line left in the buffer: ""
        System.out.println();
        System.out.println("[" + name + "]");
    }
}

/* Expected output:
Age: Name:
age = 20, name = [Ada Yilmaz]
Age: Name:
[]
*/
