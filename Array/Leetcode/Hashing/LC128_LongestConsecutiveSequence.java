package Leetcode.Hashing;

/*

Problem: Longest Consecutive Sequence (LeetCode 128)

Problem Statement:
Given an unsorted integer array, find the length of the longest consecutive elements sequence.

Approach: HashSet + Sequence Detection

Algorithm:
1. Insert all array elements into a HashSet.
2. Traverse the elements in the set.
3. Start counting only if num - 1 is not present.
4. Check consecutive elements using num + 1.
5. Calculate the sequence length.
6. Update the maximum length and return it.

Time Complexity: O(n) average
Space Complexity: O(n)

*/

import java.util.HashSet;

public class LC128_LongestConsecutiveSequence {

    public int longestConsecutive(int[] nums) {

        HashSet<Integer> set = new HashSet<>();

        for (int num : nums) {
            set.add(num);
        }

        int maxLength = 0;

        for (int num : set) {

            if (!set.contains(num - 1)) {

                int current = num;
                int length = 1;

                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }

                maxLength = Math.max(maxLength, length);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {

        LC128_LongestConsecutiveSequence obj =
                new LC128_LongestConsecutiveSequence();

        int[] nums = {100, 4, 200, 1, 3, 2};

        int result = obj.longestConsecutive(nums);

        System.out.println("Longest Consecutive Length: " + result);
    }
}
//output :->Longest Consecutive Length: 4
