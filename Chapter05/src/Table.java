/*
 * A simple table with escape sequences (Getting Started with Java Study Question 14).
 * Expected 6 lines: "Course  Credits", "Java    4", "Path: C:\docs", "He said "okay"", "A", "B".
 */
public class Table {
    public static void main(String[] args) {
        System.out.println("Course\tCredits");
        System.out.println("Java\t4");
        System.out.println("Path: C:\\docs");
        System.out.println("He said \"okay\"");
        System.out.print("A\nB\n");
    }
}

/* Expected output:
Course	Credits
Java	4
Path: C:\docs
He said "okay"
A
B
*/
