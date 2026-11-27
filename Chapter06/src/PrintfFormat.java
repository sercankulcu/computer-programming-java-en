/*
 * Formatted output: printf (Variables: "Formatted Output: printf", "Reading a printf Format Step by Step";
 * Practice Questions 34). The default locale decides the decimal separator; the last line shows the Turkish
 * locale explicitly (a comma instead of a point).
 * Expected: "Ada         87.46", "Ada     |  3.14|00042", "Can   |  2.718|0007".
 */
import java.util.Locale;

public class PrintfFormat {
    public static void main(String[] args) {
        String name = "Ada";
        double avg = 87.456;
        System.out.printf("%-10s %6.2f%n", name, avg);

        System.out.printf("%-8s|%6.2f|%05d%n",
                          "Ada", 3.14159, 42);

        // Question 34
        System.out.printf("%-6s|%7.3f|%04d%n",
                "Can", 2.71828, 7);

        // The same format with the Turkish locale
        System.out.println(String.format(new Locale("tr", "TR"), "Turkish locale: %6.2f", 3.14159));
    }
}

/* Expected output:
Ada         87.46
Ada     |  3.14|00042
Can   |  2.718|0007
Turkish locale:   3,14
*/
