package Leetcode.SlidingWindow;


/*
 * Problem: Minimum Window Substring
 * LeetCode: 76
 * Difficulty: Hard
 *
 * Problem Statement:
 * Find the minimum-length substring of s that contains
 * all characters of t, including their required frequencies.
 * Return an empty string if no valid window exists.
 *
 * Approach:
 * Variable-Size Sliding Window + HashMap
 *
 * Algorithm:
 * 1. Store the frequency of each character in t.
 * 2. Expand the window using the right pointer.
 * 3. Update character frequencies in the current window.
 * 4. Track how many required character frequencies are satisfied.
 * 5. When all requirements are satisfied, shrink the window
 *    from the left to find the smallest valid substring.
 * 6. Store the minimum window's starting index and length.
 * 7. Return the minimum substring.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n + m)
 *
 * n = length of s
 * m = length of t
 */

import java.util.HashMap;

public class LC076_MinimumWindowSubstring {

    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> target = new HashMap<>();
        HashMap<Character, Integer> window = new HashMap<>();

        for (int i = 0; i < t.length(); i++) {
            target.put(t.charAt(i),
                target.getOrDefault(t.charAt(i), 0) + 1);
        }

        int minLength = Integer.MAX_VALUE;
        int left = 0;
        int formed = 0;
        int required = target.size();
        int startIndex = 0;

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);

            window.put(ch, window.getOrDefault(ch, 0) + 1);

            if (target.containsKey(ch)) {
                if (window.get(ch).equals(target.get(ch))) {
                    formed++;
                }
            }

            while (formed == required) {
                int currentLength = right - left + 1;

                if (currentLength < minLength) {
                    minLength = currentLength;
                    startIndex = left;
                }

                char leftChar = s.charAt(left);

                if (target.containsKey(leftChar)) {
                    window.put(leftChar, window.get(leftChar) - 1);

                    if (window.get(leftChar) < target.get(leftChar)) {
                        formed--;
                    }
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(startIndex, startIndex + minLength);
    }

    public static void main(String[] args) {
        LC076_MinimumWindowSubstring obj =
            new LC076_MinimumWindowSubstring();

        String s = "ADOBECODEBANC";
        String t = "ABC";

        System.out.println(obj.minWindow(s, t));
    }
}
//output :->BANC