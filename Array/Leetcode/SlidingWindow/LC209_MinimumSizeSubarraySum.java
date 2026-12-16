package Leetcode.SlidingWindow;

/*
Problem: Minimum Size Subarray Sum (LeetCode 209)

Problem Statement:
Find the minimum length of a contiguous subarray whose sum is greater than or equal to target. Return 0 if no such subarray exists.

Approach: Variable-Size Sliding Window

Algorithm:
1. Initialize left = 0, sum = 0.
2. Expand the window by moving right.
3. Add the current element to sum.
4. While sum >= target, update minimum length.
5. Shrink the window by subtracting nums[left] and incrementing left.
6. Return minimum length, or 0 if no valid window exists.

Time Complexity: O(n)
Space Complexity: O(1)
*/
public class LC209_MinimumSizeSubarraySum {

    public int minSubArrayLen(int target, int[] nums) {

        int left = 0;
        int sum = 0;
        int minLength = Integer.MAX_VALUE;

        for (int right = 0; right < nums.length; right++) {

            sum += nums[right];

            while (sum >= target) {

                minLength = Math.min(
                    minLength, right - left + 1
                );

                sum -= nums[left];
                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return 0;
        } else {
            return minLength;
        }
    }

    public static void main(String[] args) {

        LC209_MinimumSizeSubarraySum obj =
                new LC209_MinimumSizeSubarraySum();

        int target = 7;
        int[] nums = {2, 3, 1, 2, 4, 3};

        System.out.println(obj.minSubArrayLen(target, nums));
    }
}
//output :->2
