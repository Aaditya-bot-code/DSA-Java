package Strings.Leetcode.Hashing_Frequency;

/*
 * Problem: Word Pattern
 * LeetCode: 290
 * Difficulty: Easy
 *
 * Problem Statement:
 * Given a pattern and a string s, determine whether s
 * follows the same pattern. Each character must map to
 * exactly one word, and each word must map to exactly
 * one character.
 *
 * Approach: Two HashMaps
 *
 * Algorithm:
 * 1. Create two HashMaps:
 *    - Character to String mapping.
 *    - String to Character mapping.
 * 2. Split the input string into individual words.
 * 3. Check if the number of words equals pattern length.
 * 4. Traverse the words and pattern simultaneously.
 * 5. Check if an existing character mapping conflicts.
 * 6. Check if an existing word mapping conflicts.
 * 7. Update both HashMaps.
 * 8. Return true if all mappings are valid.
 *
 * Time Complexity: O(N + K)
 * Space Complexity: O(N + K)
 *
 * N = Number of characters in pattern
 * K = Total number of characters in s
 */

import java.util.HashMap;

public class LC290_WordPattern {

    public boolean wordPattern(String pattern, String s) {

        HashMap<Character, String> map1 = new HashMap<>();
        HashMap<String, Character> map2 = new HashMap<>();

        String words[] = s.split(" ");

        if (words.length != pattern.length()) {
            return false;
        }

        for (int i = 0; i < words.length; i++) {

            Character ch = pattern.charAt(i);

            if (map1.containsKey(ch) && !map1.get(ch).equals(words[i])) {
                return false;
            }

            if (map2.containsKey(words[i]) && !map2.get(words[i]).equals(ch)) {
                return false;
            }

            map1.put(ch, words[i]);
            map2.put(words[i], ch);
        }

        return true;
    }

    public static void main(String[] args) {

        LC290_WordPattern obj = new LC290_WordPattern();

        String pattern = "abba";
        String s = "dog cat cat dog";

        System.out.println(obj.wordPattern(pattern, s));
    }
}
//output :->true