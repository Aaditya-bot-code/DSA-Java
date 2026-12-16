package Leetcode.PrefixSum;

/*
 * Problem: Product of Array Except Self
 * LeetCode: 238
 * Difficulty: Medium
 *
 * Problem Statement:
 * Return an array where each element contains the product
 * of all elements in the input array except itself.
 * Do not use division.
 *
 * Approach: Prefix Product + Suffix Product
 *
 * Algorithm:
 * 1. Traverse from left to right and store the prefix
 *    product at each index.
 * 2. Traverse from right to left using a suffix product.
 * 3. Multiply each result element by its suffix product.
 * 4. Return the result array.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1) auxiliary space
 * (Output array is not counted.)
 */

public class LC238_ProductOfArrayExceptSelf {

    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        int prefix = 1;

        for (int i = 0; i < n; i++) {
            result[i] = prefix;
            prefix *= nums[i];
        }

        int suffix = 1;

        for (int i = n - 1; i >= 0; i--) {
            result[i] *= suffix;
            suffix *= nums[i];
        }

        return result;
    }

    public static void main(String[] args) {
        LC238_ProductOfArrayExceptSelf obj =
            new LC238_ProductOfArrayExceptSelf();

        int[] nums = {1, 2, 3, 4};
        int[] result = obj.productExceptSelf(nums);

        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
//output :->24 12 8 6