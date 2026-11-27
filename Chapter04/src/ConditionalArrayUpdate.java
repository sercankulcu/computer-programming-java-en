/*
 * Conditional array update (Algorithms Study Question 30).
 * Even numbers x2, odd numbers divisible by 3 x3; because of "else if" only the first true branch runs.
 * Expected: 40 45 32 12 20 19 24 5 9 13; if the factors swap places: 60 30 48 18 30 19 36 5 6 13.
 */
public class ConditionalArrayUpdate {

    static void print(int[] arr) {
        for (int i = 0; i < arr.length; i++) System.out.print(arr[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {20, 15, 16, 6, 10, 19, 12, 5, 3, 13};
        for (int i = 0; i <= 9; i++) {
            if (arr[i] % 2 == 0)
                arr[i] = arr[i] * 2;
            else if (arr[i] % 3 == 0)
                arr[i] = arr[i] * 3;
        }
        print(arr);

        // If the factors swap places: even numbers x3, odd numbers divisible by 3 x2
        int[] arr2 = {20, 15, 16, 6, 10, 19, 12, 5, 3, 13};
        for (int i = 0; i <= 9; i++) {
            if (arr2[i] % 2 == 0)
                arr2[i] = arr2[i] * 3;
            else if (arr2[i] % 3 == 0)
                arr2[i] = arr2[i] * 2;
        }
        print(arr2);
    }
}

/* Expected output:
40 45 32 12 20 19 24 5 9 13
60 30 48 18 30 19 36 5 6 13
*/
