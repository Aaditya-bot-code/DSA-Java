package Leetcode.TwoPointer;

/*
 * Problem: Trapping Rain Water
 * LeetCode: 42
 * Difficulty: Hard
 * Approach: Two Pointers (Left Max and Right Max)
 *
 * Problem Statement:
 * Given an array representing elevation heights, calculate
 * the total amount of rainwater that can be trapped.
 *
 * Approach:
 * Use two pointers with leftMax and rightMax to track the
 * maximum heights from both sides. Process the side with
 * the smaller current height.
 *
 * Algorithm:
 * 1. Initialize pointers at both ends and maxima to zero.
 * 2. While left < right:
 *    - If left height < right height, update leftMax
 *      and add trapped water at left.
 *    - Otherwise, update rightMax and add trapped water
 *      at right.
 * 3. Move the processed pointer.
 * 4. Return the total trapped water.
 *
 * Complexity:
 * Time: O(n)
 * Space: O(1)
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

    public static void main(String[] args) {

        LC042_TrappingRainWater obj =
                new LC042_TrappingRainWater();

        int[] height = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        int result = obj.trap(height);

        System.out.println("Trapped Rain Water: " + result);
    }
}

//output :-> Trapped Rain Water: 6
