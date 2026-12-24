package Strings.Leetcode.Basic_Manipulation;

/*
 * LeetCode 125: Valid Palindrome
 *
 * Problem:
 * Given a string, determine whether it is a palindrome,
 * considering only alphanumeric characters and ignoring cases.
 *
 * Approach:
 * Two Pointers
 * Use one pointer at the beginning and another at the end.
 * Skip non-alphanumeric characters and compare characters
 * after converting them to lowercase.
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = s.length() - 1.
 * 2. Traverse while left < right.
 * 3. Skip non-alphanumeric characters from both ends.
 * 4. Compare characters after converting them to lowercase.
 * 5. If they differ, return false.
 * 6. Otherwise, move both pointers inward.
 * 7. Return true if all characters match.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

public class LC125_ValidPalindrome {

    public boolean isPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (!Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            else if (!Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            else {

                if (Character.toLowerCase(s.charAt(left)) ==
                    Character.toLowerCase(s.charAt(right))) {

                    left++;
                    right--;

                }
                else {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        LC125_ValidPalindrome obj = new LC125_ValidPalindrome();

        String s = "A man, a plan, a canal: Panama";

        boolean result = obj.isPalindrome(s);

        System.out.println("Is Palindrome: " + result);
    }
}
//output :->Is Palindrome: true
