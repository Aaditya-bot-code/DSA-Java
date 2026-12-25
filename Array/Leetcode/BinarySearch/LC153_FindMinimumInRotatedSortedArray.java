package Leetcode.BinarySearch;

/*
 * Problem: Find Minimum in Rotated Sorted Array
 * LeetCode: 153
 * Difficulty: Medium
 *
 * Problem Statement:
 * Given a sorted array that has been rotated between
 * 1 and n times, find the minimum element.
 * All elements are unique.
 *
 * Approach: Binary Search
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = n - 1.
 * 2. Calculate the middle index.
 * 3. If nums[mid] > nums[right], search the right half.
 * 4. Otherwise, search the left half including mid.
 * 5. Repeat until left == right.
 * 6. Return nums[left].
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */
class LC153_FindMinimumInRotatedSortedArray {

    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return nums[left];
    }

    public static void main(String[] args) {
        LC153_FindMinimumInRotatedSortedArray obj =
                new LC153_FindMinimumInRotatedSortedArray();

        int[] nums = {3, 4, 5, 1, 2};

        System.out.println(obj.findMin(nums));
    }
}
//output :->1