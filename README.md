# Computer Fundamentals and Introduction to Programming in Java

Java code examples for the undergraduate **Computer Fundamentals and Introduction to Programming** course at Giresun University (English edition; the Turkish edition is [computer-programming-java](https://github.com/sercankulcu/computer-programming-java)). Each `ChapterNN/src` folder holds chapter NN of the course and contains the code shown on that chapter's slides and study questions as small runnable programs. Class, method and variable names follow the slides, so each program's output can be compared directly with the slide examples.

Course page and slides: <https://sercankulcu.github.io/teaching/computer-and-introduction-to-programming/?lang=en>

## Chapters

| Folder | Chapter | Programs |
|---|---|---|
| `Chapter04` | Programming, Algorithms and Flowcharts | Swapping with a temporary variable, factorial and Fibonacci with trace tables, accumulating products, palindrome, primality and next/previous prime, digit sum and count, linear and binary search, selection/bubble/insertion sort, letter grade (buggy vs. fixed), sequential/conditional/loop flowcharts in Java, counters and accumulators, nested loops and patterns, number-guessing game, basic constructs |
| `Chapter05` | Java and the First Program | First program and comment styles, `print` vs. `println`, line endings, escape sequences, tab-aligned output, string vs. number `+`, expressions/statements/blocks, the four error types, integer division, test tables, source file structure |
| `Chapter06` | Variables, Data Types and Operators | Integer overflow and range constants, floating-point comparison, `char` arithmetic, declarations and primitive types, widening/narrowing casts, integer vs. floating division, division by zero and `NaN`, `++`/`--`, compound assignment, operator precedence, short-circuit evaluation, `Scanner` pitfalls, `printf`, `Math`, swapping, unit conversions |
| `Chapter07` | Conditionals | `if`/`else`, `else if` grade chain, nested and independent decisions, dangling `else`, logical and short-circuit operators, ternary operator, `==` vs. `equals`, `switch` (arrow form, `yield`, classic fall-through), odd/even, absolute value, leap year, quadratic equation, max of three, calculator, common `if` pitfalls |
| `Chapter08` | Loops | `for`/`while`/`do-while`, `break`/`continue` and labeled `break`, bounded infinite loop, floating-point loop counter, off-by-one errors, digit count/sum, reverse and palindrome numbers, Armstrong and perfect numbers, decimal to binary, power, primes, Fibonacci, sentinel input, nested loops and star patterns, factorial overflow |
| `Chapter09` | Methods | Definition and call, call stack, `static` vs. instance, `void` methods, early return, pass-by-value and the swap pitfall, overloading, varargs, scope and shadowing, `isPrime`/`nextPrime`/`previousPrime`, GCD/LCM, decomposition, `power` with negative exponents, combinations, pure methods |
| `Chapter10` | Arrays | Creating and traversing arrays, out-of-bounds errors, sum/average/min/max, reversal and rotation, frequency counting, sieve of Eratosthenes, copying (reference vs. `clone`/`copyOf`/`arraycopy`), `Arrays` utilities, linear and binary search, bubble and insertion sort, 2D and jagged arrays, shallow-copy pitfall, matrices, median |
| `Chapter11` | Strings | Creating strings, immutability, common `String` methods, `substring`, `split`/`replace`/`join`, `==` vs. `equals` and the string pool, `compareTo`, Turkish locale, `Scanner` pitfalls, `StringBuilder`, reversal and palindrome, vowel/word/character counting, Caesar cipher, `printf`, UTF-16 length |
| `Chapter12` | Recursion | Factorial and 1..n sum with call traces, digit operations, recursive palindrome, Euclid's GCD, Towers of Hanoi, power and fast power, recursive binary search, merge sort, string reversal, subsets by backtracking, stack overflow, Fibonacci and memoization, tail recursion, decimal to binary, binomial coefficient |

Chapters 1–3 of the course (computer fundamentals, operating systems, office applications) have no code examples.

## Running the examples

Requires **JDK 17 or later** (Chapter 7 uses `switch` expressions).

Every file is a standalone program with a `main` method in the default package, and no program waits for keyboard input: programs that demonstrate `Scanner` read from a fixed string, and random numbers use a fixed seed. Code that does not compile or that runs forever on the slides is shown as comments or run with a bounded loop; runtime errors are caught and their messages printed. To compile and run one chapter:

```bash
cd Chapter08/src
javac -d ../bin *.java
java -cp ../bin Fibonacci
```

Each folder is also an Eclipse project (`File > Import > Existing Projects into Workspace`).

Comments, identifiers and output are in English. Source files that print Turkish letters (locale demos) use `\uXXXX` escapes, so every file compiles with any platform encoding. Terms follow the course glossary: <https://sercankulcu.github.io/files/computer/Dictionary.html>

## Automatic check

`ci/run_examples.py` compiles every `ChapterNN` folder with JDK 21, runs every program and compares its output with the expected output at the end of the file. GitHub Actions runs it on every push. A program whose output changes from run to run (timings, random numbers, thread order, the network) says so above its expected output and only has to run; the window programs of a Swing chapter are skipped, since the check runs without a screen. To run the check locally:

```bash
python ci/run_examples.py            # every chapter
python ci/run_examples.py Chapter03    # one chapter
```

## Contact

For questions or suggestions, contact [Sercan Külcü](https://github.com/sercankulcu) or open an issue on GitHub.
