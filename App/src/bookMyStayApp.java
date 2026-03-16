import java.util.Stack;

class PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "racecar";

        // Two-Pointer Approach
        long start1 = System.nanoTime();
        boolean result1 = twoPointerCheck(word);
        long end1 = System.nanoTime();

        // Stack Approach
        long start2 = System.nanoTime();
        boolean result2 = stackCheck(word);
        long end2 = System.nanoTime();

        // Recursive Approach
        long start3 = System.nanoTime();
        boolean result3 = recursiveCheck(word, 0, word.length() - 1);
        long end3 = System.nanoTime();

        System.out.println("Two-Pointer Result: " + result1);
        System.out.println("Execution Time (ns): " + (end1 - start1));
        System.out.println();

        System.out.println("Stack Result: " + result2);
        System.out.println("Execution Time (ns): " + (end2 - start2));
        System.out.println();

        System.out.println("Recursive Result: " + result3);
        System.out.println("Execution Time (ns): " + (end3 - start3));
    }

    // Two-Pointer Method
    public static boolean twoPointerCheck(String word) {

        int start = 0;
        int end = word.length() - 1;

        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    // Stack Method
    public static boolean stackCheck(String word) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) != stack.pop()) {
                return false;
            }
        }

        return true;
    }

    // Recursive Method
    public static boolean recursiveCheck(String word, int start, int end) {

        if (start >= end)
            return true;

        if (word.charAt(start) != word.charAt(end))
            return false;

        return recursiveCheck(word, start + 1, end - 1);
    }
}