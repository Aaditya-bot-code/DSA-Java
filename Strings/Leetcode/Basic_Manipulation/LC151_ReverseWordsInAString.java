package Strings.Leetcode.Basic_Manipulation;

/*
 * LeetCode 151: Reverse Words in a String
 *
 * Problem:
 * Given a string containing words separated by spaces,
 * reverse the order of words.
 * Remove leading, trailing, and extra spaces between words.
 *
 * Approach:
 * String Manipulation
 * Trim the string, split it using one or more whitespace
 * characters, and append words in reverse order.
 *
 * Algorithm:
 * 1. Create an empty StringBuilder.
 * 2. Trim the input string to remove leading and trailing spaces.
 * 3. Split the string using "\\s+".
 * 4. Traverse the words array from right to left.
 * 5. Append each word to the StringBuilder.
 * 6. Add a space between words.
 * 7. Return the resulting string.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(N)
 */

public class LC151_ReverseWordsInAString {

    public String reverseWords(String s) {

        StringBuilder result = new StringBuilder();

        String words[] = s.trim().split("\\s+");

        for (int i = words.length - 1; i >= 0; i--) {

            result.append(words[i]);

            if (i != 0) {
                result.append(" ");
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {

        LC151_ReverseWordsInAString obj =
                new LC151_ReverseWordsInAString();

        String s = "  the sky is blue  ";

        String result = obj.reverseWords(s);

        System.out.println("Reversed Words: " + result);
    }
}
//output :->Reversed Words: blue is sky the