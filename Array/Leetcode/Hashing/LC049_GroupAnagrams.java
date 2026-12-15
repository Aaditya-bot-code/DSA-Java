package Leetcode.Hashing;
/*

Problem: Group Anagrams (LeetCode 49)

Problem Statement:
Given an array of strings, group words that are anagrams of each other.

Approach: HashMap + Sorting

Algorithm:
1. Create a HashMap to store sorted strings as keys.
2. Traverse each word in the array.
3. Convert the word into a character array and sort it.
4. Use the sorted string as the HashMap key.
5. Add the original word to the corresponding list.
6. Return all grouped lists.

Time Complexity: O(n * k log k)
Space Complexity: O(n * k)

Where:
n = Number of words
k = Maximum length of a word

*/

import java.util.*;

public class LC049_GroupAnagrams {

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
//output:->[[eat, tea, ate], [tan, nat], [bat]]