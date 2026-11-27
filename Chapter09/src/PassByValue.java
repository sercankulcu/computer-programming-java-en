/*
 * Pass by value: the method gets a copy of the argument, the caller's variable does not change
 * (Slide 15, Practice Questions 13-14). A return value that is not used is lost.
 * Expected output: 5; "inner: 8", "outer: 4"; 5 and 15
 */
public class PassByValue {

    static void inc(int x) {
        x++;                       // only the copy grows
    }

    // Question 14
    static void doubleIt(int n) {
        n = n * 2;
        System.out.println("inner: " + n);
    }

    // Question 13: the version that returns a value
    static int incReturn(int x) {
        x += 10;
        return x;
    }

    public static void main(String[] args) {
        int num = 5;
        inc(num);
        System.out.println(num);        // 5

        int n = 4;
        doubleIt(n);                    // inner: 8
        System.out.println("outer: " + n);   // outer: 4

        // Question 13 (the slide calls it inc; here a separate name: incReturn)
        int a = 5;
        incReturn(a);                   // return value not used
        System.out.println(a);          // 5
        a = incReturn(a);
        System.out.println(a);          // 15
    }
}

/* Expected output:
5
inner: 8
outer: 4
5
15
*/
