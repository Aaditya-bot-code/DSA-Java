package Leetcode.PrefixSum;

/*
 * Problem: Subarray Sums Divisible by K
 * LeetCode: 974
 * Difficulty: Medium
 *
 * Problem Statement:
 * Count the number of continuous subarrays whose sum
 * is divisible by k.
 *
 * Approach: Prefix Sum + HashMap + Modulo
 *
 * Algorithm:
 * 1. Initialize prefixSum = 0 and count = 0.
 * 2. Store remainder 0 with frequency 1.
 * 3. Traverse the array and update prefixSum.
 * 4. Calculate the normalized remainder using modulo.
 * 5. Add the frequency of the same remainder to count.
 * 6. Update the frequency of the current remainder.
 * 7. Return count.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(min(n, k))
 */

import java.util.HashMap;
import java.util.Map;

public class LC974_SubarraySumsDivisibleByK {

    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> remainderCount = new HashMap<>();

        remainderCount.put(0, 1);

        int prefixSum = 0;
        int count = 0;

        for (int num : nums) {
            prefixSum += num;

            int remainder = ((prefixSum % k) + k) % k;

            count += remainderCount.getOrDefault(remainder, 0);

            remainderCount.put(
                remainder,
                remainderCount.getOrDefault(remainder, 0) + 1
            );
        }

        return count;
    }

    public static void main(String[] args) {
        LC974_SubarraySumsDivisibleByK obj =
            new LC974_SubarraySumsDivisibleByK();

        int[] nums = {4, 5, 0, -2, -3, 1};
        int k = 5;

        System.out.println(obj.subarraysDivByK(nums, k));
    }
}
//output :->7