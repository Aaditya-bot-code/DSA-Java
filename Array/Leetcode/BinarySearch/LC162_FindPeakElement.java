package Leetcode.BinarySearch;

/*
 * Problem: Find Peak Element
 * LeetCode: 162
 * Difficulty: Medium
 *
 * Problem Statement:
 * Given an array, find a peak element and return its index.
 * A peak element is strictly greater than its neighbours.
 *
 * Approach: Binary Search
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = n - 1.
 * 2. Calculate the middle index.
 * 3. If nums[mid] < nums[mid + 1],
 *    search the right half.
 * 4. Otherwise, search the left half including mid.
 * 5. Repeat until left == right.
 * 6. Return left.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class LC162_FindPeakElement {

    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < nums[mid + 1]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        LC162_FindPeakElement obj = new LC162_FindPeakElement();

        int[] nums = {1, 2, 3, 1};

        System.out.println(obj.findPeakElement(nums));
    }
}
//output :->2