package Strings.Leetcode.Hashing_Frequency;

/*
 * Problem: Group Anagrams
 * LeetCode: 49
 * Difficulty: Medium
 *
 * Problem Statement:
 * Given an array of strings, group the anagrams together.
 * Anagrams are words formed using the same characters
 * with the same frequency.
 *
 * Approach: HashMap + Sorting
 *
 * Algorithm:
 * 1. Create a HashMap where the key is the sorted word
 *    and the value is a list of original words.
 * 2. Traverse each word in the input array.
 * 3. Convert the word into a character array and sort it.
 * 4. Convert the sorted array into a String to use as a key.
 * 5. If the key does not exist, create a new ArrayList.
 * 6. Add the original word to the corresponding list.
 * 7. Return all the HashMap values.
 *
 * Time Complexity: O(N * K log K)
 * Space Complexity: O(N * K)
 *
 * N = Number of words
 * K = Maximum length of a word
 */

import java.util.*;

class LC049_GroupAnagrams {

    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (String word : strs) {

            char[] arr = word.toCharArray();
            Arrays.sort(arr);

            String key = new String(arr);

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(word);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {

        LC049_GroupAnagrams obj = new LC049_GroupAnagrams();

        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};

        List<List<String>> result = obj.groupAnagrams(strs);

        System.out.println(result);
    }
}
//output :->[[eat, tea, ate], [tan, nat], [bat]]