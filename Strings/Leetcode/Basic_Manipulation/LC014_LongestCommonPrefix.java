package Strings.Leetcode.Basic_Manipulation;

/*
 * LeetCode 14: Longest Common Prefix
 *
 * Problem:
 * Find the longest common prefix string amongst an array of strings.
 * If there is no common prefix, return an empty string.
 *
 * Approach:
 * Horizontal Scanning
 * Start with the first string as the prefix.
 * Compare it with every subsequent string.
 * If a string does not start with the current prefix,
 * keep reducing the prefix until it matches.
 *
 * Algorithm:
 * 1. Initialize prefix with the first string.
 * 2. Iterate through the remaining strings.
 * 3. Check whether the current string starts with prefix.
 * 4. If not, remove the last character from prefix.
 * 5. Return the final prefix.
 *
 * Time Complexity: O(N * M)
 * N = Number of strings, M = Maximum length of a string.
 *
 * Space Complexity: O(1) auxiliary space.
 */

public class LC014_LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        String prefix = strs[0];

        for (int i = 1; i < strs.length; i++) {

            String current = strs[i];

            while (!current.startsWith(prefix)) {

                prefix = prefix.substring(0, prefix.length() - 1);

                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }

        return prefix;
    }

    public static void main(String[] args) {

        LC014_LongestCommonPrefix obj =
                new LC014_LongestCommonPrefix();

        String[] strs = {"flower", "flow", "flight"};

        String result = obj.longestCommonPrefix(strs);

        System.out.println("Longest Common Prefix: " + result);
    }
}
//output :->Longest Common Prefix: fl