/*
 * Seconds -> hours:minutes:seconds with / and % (Variables: "Converting Seconds to Hours (3725)";
 * Practice Questions 35; exercises). 3725 -> 1:02:05, 7384 -> 2:03:04;
 * 1575 kuruş -> 15 lira 75 kuruş; digit sum of 1234 -> 10.
 */
public class SecondsConversion {

    static void convert(int total) {
        int hours = total / 3600;
        int rem = total % 3600;
        int mins = rem / 60;
        int secs = rem % 60;
        System.out.printf("%d:%02d:%02d%n",
                          hours, mins, secs);
    }

    public static void main(String[] args) {
        convert(3725);
        convert(7384);

        // Exercise: split kuruş into lira and kuruş
        int amount = 1575;
        System.out.println(amount / 100 + " lira " + amount % 100 + " kuruş");

        // Exercise: sum of the digits of a four-digit number
        int number = 1234;
        int sum = number / 1000 + number / 100 % 10 + number / 10 % 10 + number % 10;
        System.out.println(sum);
    }
}

/* Expected output:
1:02:05
2:03:04
15 lira 75 kuruş
10
*/
