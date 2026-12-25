package Leetcode.BinarySearch;

/*
 * Problem: Binary Search
 * LeetCode: 704
 * Difficulty: Easy
 *
 * Problem Statement:
 * Given a sorted array of integers and a target,
 * return the index of the target if it exists.
 * Otherwise, return -1.
 *
 * Approach: Iterative Binary Search
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = n - 1.
 * 2. Calculate the middle index.
 * 3. If nums[mid] equals target, return mid.
 * 4. If target is greater than nums[mid],
 *    search the right half.
 * 5. Otherwise, search the left half.
 * 6. If the target is not found, return -1.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class LC704_BinarySearch {

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (target == nums[mid]) {
                return mid;
            } else if (target > nums[mid]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        LC704_BinarySearch obj = new LC704_BinarySearch();

        int[] nums = {1, 3, 5, 7, 9};
        int target = 5;

        System.out.println(obj.search(nums, target));
    }
}
//output :->2