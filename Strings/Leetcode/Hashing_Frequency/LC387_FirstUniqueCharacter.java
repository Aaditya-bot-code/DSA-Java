package Strings.Leetcode.Hashing_Frequency;

/*
 * Problem: First Unique Character in a String
 * LeetCode: 387
 * Difficulty: Easy
 *
 * Problem Statement:
 * Given a string s, find the first non-repeating character
 * and return its index. If it does not exist, return -1.
 *
 * Approach: Character Frequency Array
 *
 * Algorithm:
 * 1. Create an integer frequency array of size 26.
 * 2. Traverse the string and count the frequency
 *    of each character.
 * 3. Traverse the string again.
 * 4. Check the frequency of each character.
 * 5. If its frequency is 1, return its index.
 * 6. If no unique character exists, return -1.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 *
 * Note: Assumes lowercase English letters (a-z).
 */

public class LC387_FirstUniqueCharacter {

    public int firstUniqChar(String s) {

        int freq[] = new int[26];

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';
            freq[index]++;
        }

        for (int i = 0; i < s.length(); i++) {
            int index = s.charAt(i) - 'a';

            if (freq[index] == 1) {
                return i;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        LC387_FirstUniqueCharacter obj = new LC387_FirstUniqueCharacter();

        String s = "leetcode";

        System.out.println(obj.firstUniqChar(s));
    }
}
//output :->0