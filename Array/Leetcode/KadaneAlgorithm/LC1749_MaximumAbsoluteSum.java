
package Leetcode.KadaneAlgorithm;

/*
 * Problem: Maximum Absolute Sum of Any Subarray
 * LeetCode: 1749
 *
 * Approach:
 * 1. Maintain maximum and minimum subarray sums using Kadane's Algorithm.
 * 2. Maximum Kadane tracks the largest positive subarray sum.
 * 3. Minimum Kadane tracks the smallest negative subarray sum.
 * 4. Compare their absolute values to find the maximum absolute sum.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC1749_MaximumAbsoluteSum {

    public int maxAbsoluteSum(int[] nums) {
        int maxAbsoluteSum = Math.abs(nums[0]);

        int maxEndingHere = nums[0];
        int minEndingHere = nums[0];

        for (int i = 1; i < nums.length; i++) {
            maxEndingHere = Math.max(maxEndingHere + nums[i], nums[i]);
            minEndingHere = Math.min(minEndingHere + nums[i], nums[i]);

            maxAbsoluteSum = Math.max(maxAbsoluteSum,
                Math.max(Math.abs(maxEndingHere), Math.abs(minEndingHere)));
        }

        return maxAbsoluteSum;
    }

    public static void main(String[] args) {
        LC1749_MaximumAbsoluteSum solution = new LC1749_MaximumAbsoluteSum();

        int[] nums = {1, -3, 2, 3, -4};

        System.out.println(solution.maxAbsoluteSum(nums));
    }
}
//output :->5
