import java.util.Scanner;

public class Main {

    // Task 1. Print Digits of a Number
    static void printDigits(int n) {
        if (n == 0) return;

        printDigits(n / 10);
        if (n % 10 != 0 || n < 10) {
            System.out.println(n % 10);
        }
    }

    // Task 2. Average of Elements
    static int sum(int[] a, int i) {
        if (i >= a.length) {
            return 0;
        }
        return a[i] + sum(a, i + 1);
    }

    //Task 3. Prime Number Check
    static boolean prime(int n, int i) {
        if (n == 1) return false;

        if (i == n) return true;

        if (n % i == 0) return false;

        return prime(n, i + 1);
    }

    // Task 4. Factorial
    static int fact(int n) {
        if (n == 1) return 1;
        return n * fact(n - 1);
    }

    // Task 5. Fibonacci Number
    static int fib(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;

        return fib(n - 1) + fib(n - 2);
    }

    // Task 6. Power Function
    static int pow(int a, int n) {
        if (n == 0) return 1;

        return a * pow(a, n - 1);
    }

    // Task 7. Reverse Output
    static void reverse(Scanner sc, int n) {
        if (n <= 0) return;

        int x = sc.nextInt();

        reverse(sc, n - 1);

        System.out.print(x + " ");
    }

    // Task 8. Check Digits in String
    static String check(String s, int i) {
        if (i == s.length()) return "Yes";

        char c = s.charAt(i);

        if (c < '0' || c > '9') return "No";

        return check(s, i + 1);
    }

    // Task 9. Count Characters in a String
    static int count(String s) {
        if (s.equals("")) return 0;

        return 1 + count(s.substring(1));
    }

    // Task 10. Greatest Common Divisor (GCD)
    static int nod(int a, int b) {
        if (b == 0) return a;

        return nod(b, a % b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Task 1
        System.out.println("Task1:");
        printDigits(5481);

        // Task 2
        System.out.println("Task2:");
        int[] arr = {3,2,4,1};
        int s = sum(arr, 0);
        System.out.println((double)s / arr.length);

        // Task 3
        System.out.println("Task3:");
        if (prime(7, 2)) System.out.println("Prime");
        else System.out.println("Composite");

        // Task 4
        System.out.println("Task4:");
        System.out.println(fact(5));

        // Task 5
        System.out.println("Task5:");
        System.out.println(fib(5));

        // Task 6
        System.out.println("Task6:");
        System.out.println(pow(2,10));

        // Task 7
        System.out.println("Task7:");
        int n = sc.nextInt();
        reverse(sc, n);

        // Task 8
        System.out.println("\nTask8:");
        String str = sc.next();
        System.out.println(check(str, 0));

        // Task 9
        System.out.println("Task9:");
        System.out.println(count("hello"));

        // Task 10
        System.out.println("Task10:");
        System.out.println(nod(32,48));
    }
}