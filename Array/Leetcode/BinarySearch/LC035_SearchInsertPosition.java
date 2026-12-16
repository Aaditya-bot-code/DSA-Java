package Leetcode.BinarySearch;

/*
 * Problem: Search Insert Position
 * LeetCode: 35
 * Difficulty: Easy
 *
 * Problem Statement:
 * Find the index of the target in a sorted array.
 * If it is not present, return the index where it
 * should be inserted to maintain sorted order.
 *
 * Approach: Standard Binary Search
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = n - 1.
 * 2. Calculate the middle index.
 * 3. If the middle element equals the target, return mid.
 * 4. If the target is greater, search the right half.
 * 5. Otherwise, search the left half.
 * 6. If the target is not found, return left.
 *
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */

public class LC035_SearchInsertPosition {

    public int searchInsert(int[] nums, int target) {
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

        return left;
    }

    public static void main(String[] args) {
        LC035_SearchInsertPosition obj =
            new LC035_SearchInsertPosition();

        int[] nums = {1, 3, 5, 6};
        int target = 2;

        System.out.println(obj.searchInsert(nums, target));
    }
}
//output :->1