class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "A man a plan a canal Panama";

        // Normalize string
        word = word.toLowerCase();
        word = word.replaceAll("\\s+", "");

        boolean isPalindrome = true;

        int start = 0;
        int end = word.length() - 1;

        // Two-pointer comparison
        while (start < end) {

            if (word.charAt(start) != word.charAt(end)) {
                isPalindrome = false;
                break;
            }

            start++;
            end--;
        }

        // Print result
        if (isPalindrome) {
            System.out.println("The given string is a Palindrome (Ignoring case and spaces).");
        } else {
            System.out.println("The given string is NOT a Palindrome.");
        }
    }
}