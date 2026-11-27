/*
 * The classic switch (case:) and break: without break, execution falls through to the next case
 * (Slide 27, Practice Questions 25-27). The position of default is free, but the fall-through rule applies to it too.
 * Expected output: Tue Wed | Mon Tue | Wed Thu | None Tue
 */
public class ClassicSwitch {

    public static void main(String[] args) {
        // Slide 27: day = 2, case 2 has no break -> falls through to Wed
        int day = 2;
        System.out.println("day = 2:");
        switch (day) {
            case 1: System.out.println("Mon"); break;
            case 2: System.out.println("Tue");
            case 3: System.out.println("Wed"); break;
            default: System.out.println("None");
        }

        // Question 25: if break is forgotten
        day = 1;
        System.out.println("day = 1:");
        switch (day) {
            case 1: System.out.println("Mon");
            case 2: System.out.println("Tue"); break;
            case 3: System.out.println("Wed");
            default: System.out.println("None");
        }

        // Question 26: day = 3
        day = 3;
        System.out.println("day = 3:");
        switch (day) {
            case 1: System.out.println("Mon"); break;
            case 2: System.out.println("Tue");
            case 3: System.out.println("Wed");
            case 4: System.out.println("Thu"); break;
            default: System.out.println("None");
        }

        // Question 27: default in the middle, day = 7
        day = 7;
        System.out.println("day = 7:");
        switch (day) {
            case 1: System.out.println("Mon"); break;
            default: System.out.println("None");
            case 2: System.out.println("Tue");
        }
    }
}

/* Expected output:
day = 2:
Tue
Wed
day = 1:
Mon
Tue
day = 3:
Wed
Thu
day = 7:
None
Tue
*/
