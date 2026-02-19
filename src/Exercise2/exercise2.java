package Exercise2;

import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string to check for a palindrome: ");
        String input = sc.nextLine();
        char[] arr = input.toCharArray();

        boolean isPalindrome = palindrome(arr, 0, arr.length - 1);

        if (isPalindrome) {
            System.out.println("The string is a palindrome");
        }

        else {
            System.out.println("The string is not a palindrome");
        }

        sc.close();
    }

    //Recursive, increases low and reduces high until they are equal or different
    static boolean palindrome(char[] arr, int low, int high) {
        if (low >= high) {
            return true;
        }

        if (arr[low] != arr[high]) {
            return false;
        }

        return  palindrome(arr, low + 1, high - 1);
    }
}
