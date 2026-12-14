/*Write a program that accepts an integer and displays:

Number of digits

Sum of digits

Whether it is Prime

Whether it is Palindrome
 */


import java.util.Scanner;

public class NumberAnalysis {

    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    static boolean isPalindrome(int n) {
        int original = n, reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n /= 10;
        }
        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = sc.nextInt();

        int temp = Math.abs(num);
        int digits = 0, sum = 0;

        if (temp == 0) {
            digits = 1;
        }
        while (temp > 0) {
            sum += temp % 10;
            digits++;
            temp /= 10;
        }

        System.out.println("\n----- Result -----");
        System.out.println("Number of digits : " + digits);
        System.out.println("Sum of digits    : " + sum);
        System.out.println("Prime            : " + (isPrime(num) ? "Yes" : "No"));
        System.out.println("Palindrome       : " + (isPalindrome(num) ? "Yes" : "No"));

        sc.close();
    }
}