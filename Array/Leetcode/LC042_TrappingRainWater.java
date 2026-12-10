package Leetcode;

/*
 * Problem: Trapping Rain Water
 * LeetCode: 42
 * Difficulty: Hard
 *
 * Problem Description:
 * Given an array representing elevation heights, calculate
 * how much rainwater can be trapped between the bars.
 *
 * Approach:
 * Two Pointers (Left Maximum and Right Maximum)
 *
 * Algorithm:
 * 1. Initialize left and right pointers at opposite ends.
 * 2. Initialize leftMax and rightMax to zero.
 * 3. While left < right:
 *    - If height[left] < height[right]:
 *      a. Update leftMax.
 *      b. Add leftMax - height[left] to the result.
 *      c. Move left forward.
 *    - Otherwise:
 *      a. Update rightMax.
 *      b. Add rightMax - height[right] to the result.
 *      c. Move right backward.
 * 4. Return the total trapped water.
 *
 * Important Observation:
 * The side with the smaller current height determines
 * the amount of water that can safely be calculated.
 * Water trapped at a position depends on the smaller
 * of its left and right maximum heights.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC042_TrappingRainWater {
    public int trap(int[] height) {
        int leftMax = 0;
        int rightMax = 0;
        int l = 0;
        int r = height.length - 1;
        int result = 0;

        while (l < r) {
            if (height[l] < height[r]) {
                leftMax = Math.max(leftMax, height[l]);
                result += leftMax - height[l];
                l++;
            } else {
                rightMax = Math.max(rightMax, height[r]);
                result += rightMax - height[r];
                r--;
            }
        }

        return result;
    }
}
