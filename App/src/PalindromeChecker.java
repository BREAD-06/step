class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "level";
        char[] characters = new char[word.length()];

        for (int i = 0; i < word.length(); i++)
        {
            characters[i] = word.charAt(i);
        }

        int start = 0;
        int end = characters.length - 1;
        boolean ispalindrome = true;

        while (start < end) {
            if (characters[start] != characters[end]) {
                ispalindrome = false;
                break;
            }

            start++;
            end--;
        }

        if (ispalindrome) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }


    }
}