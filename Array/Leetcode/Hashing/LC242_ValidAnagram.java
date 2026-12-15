package Leetcode.Hashing;

/*

Problem: Valid Anagram (LeetCode 242)

Problem Statement:
Given two strings, determine whether one string is an anagram of the other.

Approach: Frequency Array

Algorithm:
1. Check whether both strings have equal lengths.
2. Create an integer array of size 26.
3. Count the frequency of each character in the first string.
4. Decrease the frequency for each character in the second string.
5. If a required character has frequency zero, return false.
6. If all frequencies match, return true.

Time Complexity: O(n)
Space Complexity: O(1)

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

        System.out.println("Is Anagram: " + obj.isAnagram(s, t));
    }
}
//output :->Is Anagram: true