
package Leetcode.KadaneAlgorithm;

/*
 * Problem: Maximum Sum Circular Subarray (LeetCode 918)
 *
 * Statement:
 * Given a circular integer array nums, find the maximum
 * possible sum of a non-empty subarray.
 *
 * Approach:
 * Use Kadane's Algorithm twice simultaneously:
 * 1. Find the maximum subarray sum.
 * 2. Find the minimum subarray sum.
 *
 * The maximum circular sum can be calculated by
 * subtracting the minimum subarray sum from totalSum.
 *
 * Algorithm:
 * 1. Initialize maximum and minimum Kadane variables
 *    with the first element.
 * 2. Traverse the array and update:
 *    a. Maximum ending subarray sum.
 *    b. Minimum ending subarray sum.
 *    c. Global maximum and minimum sums.
 *    d. Total array sum.
 * 3. If all elements are negative, return maxSum.
 * 4. Otherwise, return max(maxSum, totalSum - minSum).
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC918_MaximumSumCircularSubarray {

    public int maxSubarraySumCircular(int[] nums) {

        int maxEndingHere = nums[0];
        int minEndingHere = nums[0];

        int minSum = nums[0];
        int maxSum = nums[0];

        int totalSum = nums[0];

        for (int i = 1; i < nums.length; i++) {

            minEndingHere = Math.min(nums[i], minEndingHere + nums[i]);
            maxEndingHere = Math.max(nums[i], maxEndingHere + nums[i]);

            minSum = Math.min(minSum, minEndingHere);
            maxSum = Math.max(maxSum, maxEndingHere);

            totalSum += nums[i];
        }

        if (maxSum < 0) {
            return maxSum;
        }

        return Math.max(maxSum, totalSum - minSum);
    }

    public static void main(String[] args) {

        LC918_MaximumSumCircularSubarray solution =
                new LC918_MaximumSumCircularSubarray();

        int[] nums = {5, -3, 5};

        System.out.println(solution.maxSubarraySumCircular(nums));
    }
}
//output :->10