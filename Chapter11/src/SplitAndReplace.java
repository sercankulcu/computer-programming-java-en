// split, replace, replaceAll, replaceFirst, join, valueOf and format
// (Slides: split and replace Step by Step; replace, replaceAll, join, valueOf, format; Practice Questions 13, 16, 30).
// Expected output: "[a, b, , c] 4", "aLi veLi", "ali veli"; the table values (bonono, bANANa, a#b#c#, ...);
// Question 13: 4; Question 16: "a-b-c3.5"; Question 30: 3.
import java.util.Arrays;
import java.util.Locale;

public class SplitAndReplace {

	public static void main(String[] args) {
		String[] p = "a,b,,c".split(",");
		System.out.println(Arrays.toString(p) + " " + p.length); // [a, b, , c] 4
		String s = "ali veli";
		String t = s.replace('l', 'L');
		System.out.println(t); // aLi veLi
		System.out.println(s); // ali veli (s did not change)

		System.out.println("banana".replace('a', 'o'));                    // bonono
		System.out.println("banana".replace("an", "AN"));                  // bANANa
		System.out.println("a1b22c333".replaceAll("[0-9]+", "#"));         // a#b#c#
		System.out.println("a1b22c333".replaceFirst("[0-9]+", "#"));       // a#b22c333
		System.out.println("Ada   Can  Ece".replaceAll(" +", " "));        // Ada Can Ece
		System.out.println(String.join(", ", "Ada", "Can", "Ece"));        // Ada, Can, Ece
		System.out.println(String.valueOf(3.5) + " / " + String.valueOf(new char[]{'h', 'i'}));  // 3.5 / hi
		System.out.println(String.format(Locale.US, "%.2f", 3.14159));     // 3.14
		System.out.println(String.format(Locale.US, "%5d|%-5d|%05d", 42, 42, 42));  //    42|42   |00042
		System.out.println(String.format(Locale.US, "%,d", 1234567));      // 1,234,567

		// Question 13: the gap between two consecutive commas goes into the array as an empty string
		System.out.println("elma,armut,,kiraz".split(",").length);         // 4
		// Only trailing empty parts are dropped
		System.out.println("a,b,,".split(",").length);                     // 2

		// Question 16
		System.out.println(String.join("-", "a", "b", "c") + String.valueOf(3.5));   // a-b-c3.5

		// Question 30: " +" is one or more spaces
		String k = "  Ali ata  bak ";
		System.out.println(k.trim().split(" +").length);   // 3
		System.out.println(k.trim().split(" ").length);    // 4 (an empty part between the double space)
	}
}

/* Expected output:
[a, b, , c] 4
aLi veLi
ali veli
bonono
bANANa
a#b#c#
a#b22c333
Ada Can Ece
Ada, Can, Ece
3.5 / hi
3.14
   42|42   |00042
1,234,567
4
2
a-b-c3.5
3
4
*/
