package Leetcode.BinarySearch;

/*
 * Problem: Find First and Last Position of Element in Sorted Array
 * LeetCode: 34
 * Difficulty: Medium
 *
 * Problem Statement:
 * Find the starting and ending positions of a target
 * in a sorted array. Return [-1, -1] if not found.
 *
 * Approach: Binary Search
 *
 * Algorithm:
 * 1. Perform binary search to find the first occurrence.
 * 2. When the target is found, store its index and
 *    continue searching in the left half.
 * 3. Perform another binary search to find the last occurrence.
 * 4. When the target is found, store its index and
 *    continue searching in the right half.
 * 5. Return both indices.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC034_FindFirstAndLastPosition {

    public int[] searchRange(int[] nums, int target) {
        int first = -1;
        int last = -1;

        int left = 0;
        int right = nums.length - 1;

        // Find first occurrence
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                first = mid;
                right = mid - 1;
            } else if (target > nums[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        left = 0;
        right = nums.length - 1;

        // Find last occurrence
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                last = mid;
                left = mid + 1;
            } else if (target > nums[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return new int[]{first, last};
    }

    public static void main(String[] args) {
        LC034_FindFirstAndLastPosition obj =
            new LC034_FindFirstAndLastPosition();

        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;

        System.out.println(
            Arrays.toString(obj.searchRange(nums, target))
        );
    }
}
//output :->[3, 4]