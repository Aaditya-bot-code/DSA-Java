package Leetcode.PrefixSum;

/*
 * LeetCode 724 - Find Pivot Index
 *
 * Problem:
 * Given an integer array nums, find the pivot index where
 * the sum of all elements to the left equals the sum of
 * all elements to the right.
 *
 * Approach:
 * 1. Calculate the total sum of the array.
 * 2. Maintain a running leftSum.
 * 3. Calculate rightSum using:
 *    rightSum = totalSum - leftSum - nums[i]
 * 4. If leftSum equals rightSum, return the current index.
 * 5. Otherwise, update leftSum.
 * 6. Return -1 if no pivot index exists.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC724_FindPivotIndex {

    public int pivotIndex(int[] nums) {
        int totalSum = 0;

        for (int i = 0; i < nums.length; i++) {
            totalSum += nums[i];
        }

        int leftSum = 0;

        for (int i = 0; i < nums.length; i++) {
            int rightSum = totalSum - leftSum - nums[i];

            if (leftSum == rightSum) {
                return i;
            }

            leftSum += nums[i];
        }

        return -1;
    }

    public static void main(String[] args) {
        LC724_FindPivotIndex solution = new LC724_FindPivotIndex();

        int[] nums = {1, 7, 3, 6, 5, 6};

        int result = solution.pivotIndex(nums);

        System.out.println("Pivot Index: " + result);
    }
}
//output :->Pivot Index: 3