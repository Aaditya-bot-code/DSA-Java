
package Leetcode.KadaneAlgorithm;

/*
 * LeetCode 2321 - Maximum Score Of Spliced Array
 *
 * Problem:
 * Given two integer arrays nums1 and nums2 of equal length,
 * swap at most one contiguous subarray between them to maximize
 * the sum of either array.
 *
 * Approach:
 * 1. Calculate the original sum of both arrays.
 * 2. Use Kadane's Algorithm to find the maximum gain obtainable
 *    by swapping a subarray.
 * 3. Calculate the gain for both arrays by reversing the
 *    difference between corresponding elements.
 * 4. Return the maximum resulting sum.
 *
 * Algorithm:
 * - gain1 = maximum subarray sum of (nums2[i] - nums1[i]).
 * - gain2 = maximum subarray sum of (nums1[i] - nums2[i]).
 * - Apply Kadane's Algorithm to both gain calculations.
 * - Return max(sum1 + gain1, sum2 + gain2).
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC2321_MaximumScoreOfSplicedArray {

    public int maximumsSplicedArray(int[] nums1, int[] nums2) {
        int gain1 = kadane(nums1, nums2);
        int gain2 = kadane(nums2, nums1);

        int sum1 = 0;
        int sum2 = 0;

        for (int i = 0; i < nums1.length; i++) {
            sum1 += nums1[i];
            sum2 += nums2[i];
        }

        return Math.max(sum1 + gain1, sum2 + gain2);
    }

    private int kadane(int[] nums1, int[] nums2) {
        int currentGain = 0;
        int maxGain = 0;

        for (int i = 0; i < nums1.length; i++) {
            int gain = nums2[i] - nums1[i];

            currentGain = Math.max(0, currentGain + gain);
            maxGain = Math.max(maxGain, currentGain);
        }

        return maxGain;
    }

    public static void main(String[] args) {
    LC2321_MaximumScoreOfSplicedArray solution =
            new LC2321_MaximumScoreOfSplicedArray();

    int[] nums1 = {60, 60, 60};
    int[] nums2 = {10, 90, 10};

    int result = solution.maximumsSplicedArray(nums1, nums2);

    System.out.println("Maximum Spliced Array Sum: " + result);
    }
}
//output :->Maximum Spliced Array Sum: 210