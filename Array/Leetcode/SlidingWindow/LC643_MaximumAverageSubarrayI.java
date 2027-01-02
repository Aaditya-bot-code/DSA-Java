package Leetcode.SlidingWindow;

/*
 * Problem: LC643 - Maximum Average Subarray I
 * Pattern: Fixed Size Sliding Window
 *
 * Approach:
 * 1. Calculate the sum of the first k elements.
 * 2. Slide the window by removing the outgoing element
 *    and adding the incoming element.
 * 3. Track the maximum window sum.
 * 4. Return the maximum sum divided by k.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC643_MaximumAverageSubarrayI {

    public double findMaxAverage(int[] nums, int k) {
        int windowSum = 0;

        for (int i = 0; i < k; i++) {
            windowSum += nums[i];
        }

        int maxSum = windowSum;

        for (int i = k; i < nums.length; i++) {
            windowSum = windowSum - nums[i - k] + nums[i];
            maxSum = Math.max(maxSum, windowSum);
        }

        return (double) maxSum / k;
    }

    public static void main(String[] args) {
        LC643_MaximumAverageSubarrayI obj =
                new LC643_MaximumAverageSubarrayI();

        int[] nums = {1, 12, -5, -6, 50, 3};
        int k = 4;

        System.out.println(obj.findMaxAverage(nums, k));
    }
}
//output :-> 12.75