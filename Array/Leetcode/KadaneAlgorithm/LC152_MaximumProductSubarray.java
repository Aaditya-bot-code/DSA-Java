
package Leetcode.KadaneAlgorithm;

/*
 * Problem: Maximum Product Subarray (LeetCode 152)
 *
 * Statement:
 * Given an integer array nums, find a contiguous
 * subarray that has the largest product and return it.
 *
 * Approach:
 * Use Kadane's Algorithm while tracking both maximum
 * and minimum products ending at the current position.
 * A negative number can reverse their roles.
 *
 * Algorithm:
 * 1. Initialize maxEndingHere, minEndingHere and maxProduct
 *    with the first element.
 * 2. For every remaining element:
 *    a. Store previous maximum and minimum products.
 *    b. Calculate the new maximum product.
 *    c. Calculate the new minimum product.
 *    d. Update the global maximum product.
 * 3. Return maxProduct.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC152_MaximumProductSubarray {

    public int maxProduct(int[] nums) {

        int minEndingHere = nums[0];
        int maxEndingHere = nums[0];

        int maxProduct = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int tempMax = maxEndingHere;
            int tempMin = minEndingHere;

            maxEndingHere = Math.max(nums[i],
                    Math.max(tempMax * nums[i], tempMin * nums[i]));

            minEndingHere = Math.min(nums[i],
                    Math.min(tempMax * nums[i], tempMin * nums[i]));

            maxProduct = Math.max(maxProduct, maxEndingHere);
        }

        return maxProduct;
    }

    public static void main(String[] args) {

        LC152_MaximumProductSubarray solution =
                new LC152_MaximumProductSubarray();

        int[] nums = {2, 3, -2, 4};

        System.out.println(solution.maxProduct(nums));
    }
}
//output :->6