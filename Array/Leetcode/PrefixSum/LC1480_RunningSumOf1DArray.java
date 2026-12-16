package Leetcode.PrefixSum;

/*
 * Problem: Running Sum of 1D Array
 * LeetCode: 1480
 * Difficulty: Easy
 *
 * Problem Statement:
 * Return an array where each element is the sum
 * of all elements from index 0 to the current index.
 *
 * Approach: Prefix Sum
 *
 * Algorithm:
 * 1. Initialize sum = 0.
 * 2. Traverse the input array.
 * 3. Add the current element to sum.
 * 4. Store sum in the output array.
 * 5. Return the output array.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class LC1480_RunningSumOf1DArray {

    public int[] runningSum(int[] nums) {
        int sum = 0;
        int[] output = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            output[i] = sum;
        }

        return output;
    }

    public static void main(String[] args) {
        LC1480_RunningSumOf1DArray obj =
            new LC1480_RunningSumOf1DArray();

        int[] nums = {1, 2, 3, 4};
        int[] result = obj.runningSum(nums);

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
//output :->1 3 6 10