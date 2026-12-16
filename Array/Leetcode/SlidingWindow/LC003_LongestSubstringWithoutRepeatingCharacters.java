package Leetcode.SlidingWindow;

/*
     * Problem: Longest Substring Without Repeating Characters
     * LeetCode: 3
     * Difficulty: Medium
     *
     * Problem Statement:
     * Find the length of the longest substring without
     * repeating characters.
     *
     * Approach: Variable-Size Sliding Window + HashSet
     *
     * Algorithm:
     * 1. Use two pointers: left and right.
     * 2. Expand the window by moving right.
     * 3. If the character already exists in the set,
     *    remove characters from the left until it is unique.
     * 4. Add the current character to the set.
     * 5. Update the maximum window length.
     *
     * Time Complexity: O(n)
     * Space Complexity: O(min(n, character set size))
*/

import java.util.HashSet;

public class LC003_LongestSubstringWithoutRepeatingCharacters {

    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int max = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);
            max = Math.max(max, right - left + 1);
        }

        return max;
    }

    public static void main(String[] args) {
        LC003_LongestSubstringWithoutRepeatingCharacters obj =
            new LC003_LongestSubstringWithoutRepeatingCharacters();

        String s = "abcabcbb";

        System.out.println(obj.lengthOfLongestSubstring(s));
    }
}
//output :->3