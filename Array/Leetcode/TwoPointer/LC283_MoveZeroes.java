package Leetcode.TwoPointer;

/* 
Problem Statement:
Move all zeroes to the end of the array while maintaining
the relative order of non-zero elements. Perform the operation
in-place.

Approach:
Two Pointers (Slow and Fast Pointer)

Algorithm:
1. Initialize left and right pointers at index 0.
2. Move right through the entire array.
3. If nums[right] is zero, increment right.
4. Otherwise, swap nums[right] with nums[left].
5. Increment both pointers.
6. Continue until right reaches the end.

Time Complexity: O(n)
Space Complexity: O(1)
*/

import java.util.Arrays;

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

    public static void main(String[] args) {
        LC283_MoveZeroes obj = new LC283_MoveZeroes();

        int[] nums = {0, 1, 0, 3, 12};

        obj.moveZeroes(nums);

        System.out.println("Array after moving zeroes: "
                + Arrays.toString(nums));
    }
}

//output:->Array after moving zeroes: [1, 3, 12, 0, 0]