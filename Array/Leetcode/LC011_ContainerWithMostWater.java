package Leetcode;
/*
 * Problem: Container With Most Water
 * LeetCode: 11
 * Difficulty: Medium
 *
 * Problem Description:
 * Given an array representing vertical lines, find two lines
 * that together with the x-axis can hold the maximum amount of water.
 *
 * Approach:
 * Two Pointers (Opposite Direction)
 *
 * Algorithm:
 * 1. Initialize left at index 0 and right at the last index.
 * 2. Calculate width as right - left.
 * 3. Find the smaller height using Math.min().
 * 4. Calculate the area and update maxArea if necessary.
 * 5. Move the pointer pointing to the shorter line.
 * 6. Repeat until both pointers meet.
 *
 * Important Observation:
 * The shorter line limits the water capacity.
 * Moving the pointer at the shorter line gives a chance
 * to find a taller line and potentially increase the area.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC011_ContainerWithMostWater {
    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxArea = 0;
        int width;
        int area;
        int max;

        while (left < right) {
            width = right - left;
            max = Math.min(height[left], height[right]);
            area = width * max;

            if (maxArea < area) {
                maxArea = area;
            }

            if (height[left] > height[right]) {
                right--;
            } else {
                left++;
            }
        }

        return maxArea;
    }
}
