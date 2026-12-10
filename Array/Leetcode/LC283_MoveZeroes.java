package Leetcode;
/*
 * Problem: Move Zeroes
 * LeetCode: 283
 * Difficulty: Easy
 *
 * Problem Description:
 * Move all zeroes to the end of the array while maintaining
 * the relative order of non-zero elements.
 * Perform the operation in-place.
 *
 * Approach:
 * Two Pointers (Slow and Fast Pointer)
 *
 * Algorithm:
 * 1. Initialize left and right pointers at index 0.
 * 2. Move the right pointer through the entire array.
 * 3. If nums[right] is zero, move right forward.
 * 4. Otherwise, swap nums[right] with nums[left].
 * 5. Increment both pointers.
 * 6. Continue until right reaches the end of the array.
 *
 * Important Observation:
 * The left pointer tracks the position where the next
 * non-zero element should be placed.
 * The right pointer searches for non-zero elements.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC283_MoveZeroes {
    public void moveZeroes(int[] nums) {
        int left = 0;
        int right = 0;

        while (right < nums.length) {
            if (nums[right] == 0) {
                right++;
            } else {
                int temp = nums[right];
                nums[right] = nums[left];
                nums[left] = temp;

                right++;
                left++;
            }
        }
    }
}
