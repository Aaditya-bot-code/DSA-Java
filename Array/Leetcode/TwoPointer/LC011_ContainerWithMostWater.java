package Leetcode.TwoPointer;

/*
 * Problem: Container With Most Water
 * LeetCode: 11
 * Difficulty: Medium
 * Approach: Two Pointers (Opposite Direction)
 *
 * Problem Statement:
 * Given an array representing vertical lines, find two lines
 * that can hold the maximum amount of water.
 *
 * Approach:
 * Use two pointers at opposite ends. Calculate the area using
 * the smaller height and the distance between pointers.
 * Move the pointer pointing to the shorter line.
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = n - 1.
 * 2. Calculate width and current area.
 * 3. Update maxArea if the current area is greater.
 * 4. Move the pointer with the smaller height.
 * 5. Repeat until left >= right.
 * 6. Return maxArea.
 *
 * Complexity:
 * Time: O(n)
 * Space: O(1)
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

    public static void main(String[] args) {

        LC011_ContainerWithMostWater obj =
                new LC011_ContainerWithMostWater();

        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};

        int result = obj.maxArea(height);

        System.out.println("Maximum Water Area: " + result);
    }
}

//Output :-> Maximum Water Area: 49
