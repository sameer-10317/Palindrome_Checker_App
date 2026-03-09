public class PalindromeChecker {
    public static void main(String[] args) {

        String original = "A man a plan a canal Panama";
        String normalized = original
                .toLowerCase()
                .replaceAll("[^a-z0-9]", "");

        long start1 = System.nanoTime();

        boolean isPalindrome1 = true;
        int start = 0;
        int end = normalized.length() - 1;

        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                isPalindrome1 = false;
                break;
            }
            start++;
            end--;
        }

        long end1 = System.nanoTime();

        long start2 = System.nanoTime();

        String reversed = new StringBuilder(normalized).reverse().toString();
        boolean isPalindrome2 = normalized.equals(reversed);

        long end2 = System.nanoTime();

        System.out.println("Original String: " + original);

        System.out.println("Two Pointer Result: " + isPalindrome1);
        System.out.println("Execution Time: " + (end1 - start1) + " nanoseconds");

        System.out.println("Reverse Method Result: " + isPalindrome2);
        System.out.println("Execution Time: " + (end2 - start2) + " nanoseconds");
    }
}