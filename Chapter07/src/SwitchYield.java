/*
 * Block and yield in a switch expression: yield returns a value from inside a block
 * (Slide 26, Practice Question 29).
 * Expected output: for 2024 "February" and 29, for 2023 "February" and 28
 */
public class SwitchYield {

    public static void main(String[] args) {
        int[] years = {2024, 2023};
        for (int year : years) {
            int month = 2;
            int days = switch (month) {
                case 4, 6, 9, 11 -> 30;
                case 2 -> {
                    System.out.println("February");
                    yield year % 4 == 0 ? 29 : 28;
                }
                default -> 31;
            };
            System.out.println(days);
        }
    }
}

/* Expected output:
February
29
February
28
*/
