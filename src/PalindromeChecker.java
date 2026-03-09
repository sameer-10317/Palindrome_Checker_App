import java.util.Scanner;
import java.util.Stack;
public class PalindromeChecker {
    public static boolean checkPalindrome(String original) {

        String normalized = original
                .toLowerCase()
                .replaceAll("[^a-z0-9]", "");

        int start = 0;
        int end = normalized.length() - 1;

        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {

        String original = "A man a plan a canal Panama";

        if (checkPalindrome(original)) {
            System.out.println("\"" + original + "\" is a Palindrome (Ignoring spaces & case).");
        } else {
            System.out.println("\"" + original + "\" is NOT a Palindrome.");
        }
    }
}