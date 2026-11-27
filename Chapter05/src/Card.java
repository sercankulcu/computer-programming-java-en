/*
 * Exercises: the ID card program (Getting Started with Java: "Exercises" 1-3).
 * Name, department and number with three println calls, then with one println and \n; a course-credit table with \t.
 * The values are examples; replace them with your own information.
 */
public class Card {
    public static void main(String[] args) {
        System.out.println("Ada Yilmaz");
        System.out.println("Computer Engineering");
        System.out.println("2026001");

        System.out.println("Ada Yilmaz\nComputer Engineering\n2026001");

        System.out.println("Course\tCredits");
        System.out.println("Java\t4");
        System.out.println("Physics\t3");
    }
}

/* Expected output:
Ada Yilmaz
Computer Engineering
2026001
Ada Yilmaz
Computer Engineering
2026001
Course	Credits
Java	4
Physics	3
*/
