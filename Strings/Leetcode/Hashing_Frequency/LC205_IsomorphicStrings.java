package Strings.Leetcode.Hashing_Frequency;

/*
 * Problem: Isomorphic Strings
 * LeetCode: 205
 * Difficulty: Easy
 *
 * Problem Statement:
 * Given two strings s and t, determine whether they are
 * isomorphic. Each character in s must map to exactly one
 * character in t, and vice versa.
 *
 * Approach: Two Hash Arrays
 *
 * Algorithm:
 * 1. Check if both strings have equal lengths.
 * 2. Create two integer arrays of size 256.
 * 3. Traverse both strings simultaneously.
 * 4. Compare the last recorded positions of both characters.
 * 5. If positions differ, return false.
 * 6. Otherwise, update both arrays with i + 1.
 * 7. Return true if the traversal completes.
 *
 * Time Complexity: O(N)
 * Space Complexity: O(1)
 */

public class LC205_IsomorphicStrings {

    public boolean isIsomorphic(String s, String t) {

        if (s.length() != t.length()) {
            return false;
        }

        int map1[] = new int[256];
        int map2[] = new int[256];

        for (int i = 0; i < s.length(); i++) {

            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if (map1[c1] != map2[c2]) {
                return false;
            }

            map1[c1] = i + 1;
            map2[c2] = i + 1;
        }

        return true;
    }

    public static void main(String[] args) {

        LC205_IsomorphicStrings obj = new LC205_IsomorphicStrings();

        String s = "egg";
        String t = "add";

        System.out.println(obj.isIsomorphic(s, t));
    }
}
//output :->true