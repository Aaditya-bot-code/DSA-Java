package Leetcode.PrefixSum;

/*
 * Problem: Subarray Sum Equals K
 * LeetCode: 560
 * Difficulty: Medium
 *
 * Problem Statement:
 * Count the number of continuous subarrays whose sum equals k.
 *
 * Approach: Prefix Sum + HashMap
 *
 * Algorithm:
 * 1. Initialize prefixSum = 0 and count = 0.
 * 2. Store the initial prefix sum 0 with frequency 1.
 * 3. Traverse the array and update prefixSum.
 * 4. Calculate required = prefixSum - k.
 * 5. Add the frequency of required prefix sum to count.
 * 6. Update the frequency of the current prefixSum.
 * 7. Return count.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.HashMap;
import java.util.Map;

public class LC560_SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {
        Map<Integer, Integer> prefixCount = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        prefixCount.put(0, 1);

        for (int num : nums) {
            prefixSum += num;

            int required = prefixSum - k;
            count += prefixCount.getOrDefault(required, 0);

            prefixCount.put(
                prefixSum,
                prefixCount.getOrDefault(prefixSum, 0) + 1
            );
        }

        return count;
    }

    public static void main(String[] args) {
        LC560_SubarraySumEqualsK obj = new LC560_SubarraySumEqualsK();

        int[] nums = {1, 1, 1};
        int k = 2;

        System.out.println(obj.subarraySum(nums, k));
    }
}
//output:->2