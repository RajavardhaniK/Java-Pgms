package stringPgms;

import java.util.Scanner;

public class PalindromeByLength {

    // Check if word is palindrome
    public static boolean isPalindrome(String word) {
        StringBuilder sb = new StringBuilder(word);
        return word.equals(sb.reverse().toString());
    }

    public static void main(String[] args) {
        String input = "madamdeifiedkayaklevelmomnooncivicrotator";
        int n = input.length();

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of palindrome to print: ");
        int length = sc.nextInt();

        boolean found = false;

        // Go through all possible substrings
        for (int i = 0; i < n; i++) {
            for (int j = i + length; j <= n; j++) {  // only substrings >= length
                String sub = input.substring(i, j);

                if (sub.length() == length && isPalindrome(sub)) {
                    System.out.println(sub);
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("No palindrome found with length " + length);
        }
    }
}


