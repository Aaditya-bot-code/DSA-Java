package Leetcode.BinarySearch;

/*
 * Problem: Search in Rotated Sorted Array
 * LeetCode: 33
 * Difficulty: Medium
 *
 * Problem Statement:
 * Search for a target in a rotated sorted array
 * containing distinct elements. Return its index
 * or -1 if it is not present.
 *
 * Approach: Modified Binary Search
 *
 * Algorithm:
 * 1. Calculate the middle index.
 * 2. If the middle element equals the target, return mid.
 * 3. Check which half of the array is sorted.
 * 4. Determine whether the target lies in the sorted half.
 * 5. Adjust left or right accordingly.
 * 6. Repeat until the target is found or the search ends.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class LC033_SearchInRotatedSortedArray {

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (target == nums[mid]) {
                return mid;
            }

            // Left half is sorted
            if (nums[left] <= nums[mid]) {
                if (target >= nums[left] && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            // Right half is sorted
            else {
                if (target <= nums[right] && target > nums[mid]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        LC033_SearchInRotatedSortedArray obj =
            new LC033_SearchInRotatedSortedArray();

        int[] nums = {4, 5, 6, 7, 0, 1, 2};
        int target = 0;

        System.out.println(obj.search(nums, target));
    }
}
//output :->4