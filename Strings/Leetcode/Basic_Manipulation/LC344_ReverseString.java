package Strings.Leetcode.Basic_Manipulation;

/*
 * LeetCode 344: Reverse String
 *
 * Problem:
 * Given a character array, reverse it in-place.
 * You must modify the input array without using
 * extra space for another array.
 *
 * Approach:
 * Two Pointers
 * Use one pointer at the beginning and another at the end.
 * Swap their characters and move both pointers inward.
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = s.length - 1.
 * 2. Traverse while left < right.
 * 3. Swap the characters at left and right.
 * 4. Increment left and decrement right.
 * 5. Stop when both pointers meet or cross.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC344_ReverseString {

    public void reverseString(char[] s) {

        int left = 0;
        int right = s.length - 1;

        while (left < right) {

            char ch = s[left];
            s[left] = s[right];
            s[right] = ch;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {

        LC344_ReverseString obj = new LC344_ReverseString();

        char[] s = {'h', 'e', 'l', 'l', 'o'};

        obj.reverseString(s);

        System.out.println("Reversed String: " + Arrays.toString(s));
    }
}
