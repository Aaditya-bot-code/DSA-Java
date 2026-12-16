package Leetcode.KadaneAlgorithm;

/*
 * Problem: Maximum Subarray
 * LeetCode: 53
 * Difficulty: Medium
 *
 * Problem Statement:
 * Find the contiguous subarray with the largest sum
 * and return its sum.
 *
 * Approach: Kadane's Algorithm
 *
 * Algorithm:
 * 1. Initialize currentSum and maxSum with the first element.
 * 2. Traverse the array from the second element.
 * 3. Decide whether to start a new subarray or extend
 *    the existing subarray.
 * 4. Update maxSum whenever a larger sum is found.
 * 5. Return maxSum.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC053_MaximumSubarray {

    public int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        LC053_MaximumSubarray obj = new LC053_MaximumSubarray();

        int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

        System.out.println(obj.maxSubArray(nums));
    }
}
//output :->6