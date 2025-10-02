package stringPgms;

public class CountWordsInAString {
//Word count
    public static void main(String[] args) {
        String givenText = "  This   is a   sample   text with  multiple   spaces.  ";

        // Trim leading/trailing spaces and normalize the text
        String trimmedText = givenText.trim();

        // If the trimmed text is empty, word count is 0
        if (trimmedText.isEmpty()) {
            System.out.println("Word count is 0");
            return;
        }

        int countWord = 0;

        for (int i = 0; i < trimmedText.length() - 1; i++) {
            // If current char is space and next char is not space, a new word starts
            if (trimmedText.charAt(i) == ' ' && trimmedText.charAt(i + 1) != ' ') {
                countWord++;
            }
        }

        // Add 1 for the first word
        countWord++;

        System.out.println("Word count is: " + countWord);
    }
}

