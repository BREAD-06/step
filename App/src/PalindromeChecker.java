class PalindromeChecker {

    // Public method to check palindrome
    public boolean checkPalindrome(String word) {

        // Convert string to char array
        char[] characters = new char[word.length()];

        for (int i = 0; i < word.length(); i++) {
            characters[i] = word.charAt(i);
        }

        int start = 0;
        int end = characters.length - 1;

        // Two-pointer comparison
        while (start < end) {

            if (characters[start] != characters[end]) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }
}


class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "madam";

        // Create object of PalindromeChecker
        PalindromeChecker checker = new PalindromeChecker();

        boolean result = checker.checkPalindrome(word);

        if (result) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }
    }
}