/*
 * The palindrome algorithm (Algorithms: "Example: Palindrome", Study Questions 11 and 12).
 * The text is lowercased and the spaces are removed, then compared from both ends toward the middle.
 * "Kayak" -> true (2 comparisons); "Kayik" -> false (2 comparisons); an 11-letter palindrome -> 5.
 * Note: the "Kayik" example in the notes contains the Turkish letter i without a dot; here it is written
 * without Turkish characters, the result is the same.
 */
public class Palindrome {

    static int comparisons;   // number of character comparisons made

    static boolean isPalindrome(String text) {
        // rule: lowercase, remove spaces
        text = text.toLowerCase().replace(" ", "");
        int lo = 0, hi = text.length() - 1;
        while (lo < hi) {
            comparisons++;
            if (text.charAt(lo) != text.charAt(hi))
                return false;   // stops at the first pair that differs
            lo = lo + 1;
            hi = hi - 1;
        }
        return true;
    }

    public static void main(String[] args) {
        String[] texts = {"Kayak", "Kayik", "abcdefedcba", "Ey Edip Adanada pide ye"};
        for (String t : texts) {
            comparisons = 0;
            boolean result = isPalindrome(t);
            System.out.println("\"" + t + "\" -> " + result + " (" + comparisons + " comparisons)");
        }
    }
}

/* Expected output:
"Kayak" -> true (2 comparisons)
"Kayik" -> false (2 comparisons)
"abcdefedcba" -> true (5 comparisons)
"Ey Edip Adanada pide ye" -> true (9 comparisons)
*/
