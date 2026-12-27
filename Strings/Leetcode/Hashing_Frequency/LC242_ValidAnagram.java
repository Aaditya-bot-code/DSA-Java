package Strings.Leetcode.Hashing_Frequency;

/*
 * Problem: Valid Anagram
 * LeetCode: 242
 * Difficulty: Easy
 *
 * Problem Statement:
 * Given two strings s and t, determine whether t is an
 * anagram of s. Both strings must contain the same
 * characters with the same frequencies.
 *
 * Approach: Character Frequency Array
 *
 * Algorithm:
 * 1. Check if both strings have equal lengths.
 * 2. Create an integer frequency array of size 26.
 * 3. Traverse string s and increment the frequency
 *    of each character.
 * 4. Traverse string t and decrement the frequency
 *    of each character.
 * 5. If any character's frequency is zero before
 *    decrementing, return false.
 * 6. Check the frequency array for any remaining
 *    positive values.
 * 7. Return true if all frequencies are balanced.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 *
 * Note: Assumes lowercase English letters (a-z).
 */

public class LC242_ValidAnagram {

    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int freq[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            freq[index]++;
        }

        for (int i = 0; i < t.length(); i++) {
            int index = t.charAt(i) - 'a';

            if (freq[index] == 0) {
                return false;
            }

            freq[index]--;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        LC242_ValidAnagram obj = new LC242_ValidAnagram();

        String s = "anagram";
        String t = "nagaram";

        System.out.println(obj.isAnagram(s, t));
    }
}
//output :->true