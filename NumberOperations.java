public class NumberOperations {
    // Sum of digits
    public static void sumOfDigits() {
        System.out.println("Calculate the sum of digits of a number");
        int n = 567;
        int r = 0;
        int ognum = n;
        while (n > 0) {
            int s = n % 10;
            r += s;
            n = n / 10;
        }
        System.out.print("Number: " + ognum + "\nSum of Digit: " + r);
    }

    // Reverse number
    public static void reverseNumber() {
        System.out.println("Reverse a number");
        int n = 567;
        int r = 0;
        int ognum = n;
        while (n > 0) {
            int s = n % 10;
            r = r * 10 + s;
            n = n / 10;
        }
        System.out.print("Number: " + ognum + "\nReverse number: " + r);
    }

    // Prime number
    public static void checkPrime() {
        System.out.println("Check if a number is prime");
        int i, n = 10;
        if (n < 1) {
            System.out.print(n + " is not a prime number.");
        }
        for (i = 2; i < n; i++) {
            if (n % i == 0) {
                System.out.print(n + " is not a prime number.");
                break;
            }
        }
        if (i == n) {
            System.out.print(n + " is a prime number.");
        }
    }

    // Multiplication table
    public static void multiplicationTable() {
        System.out.println("Generate multiplication table for a number");
        int n = 7;
        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " * " + i + " = " + n * i);
        }
    }

    // Sum of even and odd digits
    public static void sumEvenOddDigits() {
        System.out.println("Calculate sum of even and odd digits of a number");
        int n = 567;
        int even = 0;
        int odd = 0;
        int ognum = n;
        while (n > 0) {
            int s = n % 10;
            if (s % 2 == 0) {
                even += s;
            } else {
                odd += s;
            }
            n = n / 10;
        }
        System.out.print("Number: " + ognum + "\nSum of Even Digit: " + even + "\nSum of Odd Digit: " + odd);
    }

    // Fibonacci series
    public static void fibonacciSeries() {
        System.out.println("Generate Fibonacci series");
        int f = 0, s = 1, next;
        System.out.print(f + " " + s);
        for (int i = 0; i <= 5; i++) {
            next = f + s;
            f = s;
            s = next;
            System.out.print(" " + next);
        }
    }

    // Factorial number
    public static void factorialNumber() {
        System.out.println("Calculate factorial of a number");
        int n = 5;
        int f = 1;
        for (int i = 1; i <= 5; i++) {
            f *= i;
        }
        System.out.print("Factorial of " + n + " = " + f);
    }

    // Palindrome number
    public static void checkPalindrome() {
        System.out.println("Check if a number is palindrome");
        int n = 5235;
        int r = 0;
        int ognum = n;
        int count = 0;
        while (n > 0) {
            int s = n % 10;
            r = r * 10 + s;
            n = n / 10;
            count++;
        }
        System.out.println("Number: " + ognum + "\nReverse number: " + r + "\nNumber of digit: " + count);
        if (ognum == r) {
            System.out.print(ognum + " is Palindrome Number.");
        } else {
            System.out.print(ognum + " is not Palindrome Number.");
        }
    }

    public static void main(String[] args) {
        sumOfDigits();
        System.out.println("\n");
        reverseNumber();
        System.out.println("\n");
        checkPrime();
        System.out.println("\n");
        multiplicationTable();
        System.out.println("\n");
        sumEvenOddDigits();
        System.out.println("\n");
        fibonacciSeries();
        System.out.println("\n");
        factorialNumber();
        System.out.println("\n");
        checkPalindrome();
    }
}