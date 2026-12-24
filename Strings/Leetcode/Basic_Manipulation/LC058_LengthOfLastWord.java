package Strings.Leetcode.Basic_Manipulation;

/*
 * LeetCode 58: Length of Last Word
 *
 * Problem:
 * Given a string containing words and spaces,
 * return the length of the last word.
 *
 * Approach:
 * Reverse Traversal
 * Traverse the string from right to left.
 * Ignore trailing spaces and count characters
 * until the next space is encountered.
 *
 * Algorithm:
 * 1. Initialize count = 0.
 * 2. Traverse the string from the last index.
 * 3. Skip spaces while count is 0.
 * 4. Once counting starts, stop when a space is found.
 * 5. Increment count for every character.
 * 6. Return count.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

public class LC058_LengthOfLastWord {

    public int lengthOfLastWord(String s) {

        int count = 0;

        for (int i = s.length() - 1; i >= 0; i--) {

            if (count == 0 && s.charAt(i) == ' ') {
                continue;
            }

            if (s.charAt(i) == ' ') {
                break;
            }

            count++;
        }

        return count;
    }

    public static void main(String[] args) {

        LC058_LengthOfLastWord obj =
                new LC058_LengthOfLastWord();

        String s = "Hello World";

        int result = obj.lengthOfLastWord(s);

        System.out.println("Length of Last Word: " + result);
    }
}
//output :->Length of Last Word: 5