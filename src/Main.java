package palindromeCheckerApp;
class PalindromeChecker {
    public static void main(String[] args) {
        String input = "madam";
        String reversed = "";

        String cleanInput = input.toLowerCase();

        for (int i = cleanInput.length() - 1; i >= 0; i--) {
            reversed += cleanInput.charAt(i);
        }

        if (cleanInput.equals(reversed)) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is not a palindrome.");
        }
    }
}