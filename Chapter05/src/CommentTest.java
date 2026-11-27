// Which lines run? Comments (Getting Started with Java Study Questions 23 and 24).
// // and /* */ inside quotes are not comments, they are part of the text.
// Expected: "2", "6 // not a comment", "7 /* not a comment */".
// (This header is written with // because if */ appears inside a /* */ comment the comment ends early.)
public class CommentTest {
    public static void main(String[] args) {
        // System.out.println("1");
        System.out.println("2"); // System.out.println("3");
        /* System.out.println("4");
        System.out.println("5"); */
        System.out.println("6 // not a comment");
        System.out.println("7 /* not a comment */");

        // Question 24: /* */ comments cannot be nested; the line below gives a compile error
        // (the comment ends at the first */, the rest "rest */" is taken for code):
        //     /* outer /* inner */ rest */
    }
}

/* Expected output:
2
6 // not a comment
7 /* not a comment * /
*/
