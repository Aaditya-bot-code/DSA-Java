package Leetcode.TwoPointer;

/*
 * Problem: Squares of a Sorted Array
 * LeetCode: 977
 * Difficulty: Easy
 *
 * Problem Description:
 * Given a sorted integer array, return a new array
 * containing the squares of all elements in sorted order.
 *
 * Approach: Two Pointers
 *
 * Algorithm:
 * 1. Initialize left and right pointers at opposite ends.
 * 2. Compare the squares of both elements.
 * 3. Place the larger square at the end of the result array.
 * 4. Move the corresponding pointer.
 * 5. Decrement the result index.
 * 6. Repeat until all positions are filled.
 *
 * Important Observation:
 * The largest square must come from either the
 * leftmost or rightmost element because the input is sorted.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
 
import java.util.Arrays;

public class LC977_SquaresOfSortedArray {

    public int[] sortedSquares(int[] nums) {

        int left = 0;
        int right = nums.length - 1;

        int[] ans = new int[nums.length];
        int index = nums.length - 1;

        while (left <= right) {

            if ((nums[left] * nums[left]) >
                (nums[right] * nums[right])) {

                ans[index] = nums[left] * nums[left];
                left++;

            } else {

                ans[index] = nums[right] * nums[right];
                right--;
            }

            index--;
        }

        return ans;
    }

    public static void main(String[] args) {

        LC977_SquaresOfSortedArray obj =
                new LC977_SquaresOfSortedArray();

        int[] nums = {-4, -1, 0, 3, 10};

        int[] result = obj.sortedSquares(nums);

        System.out.println("Sorted Squares: "
                + Arrays.toString(result));
    }
}

//output :->Sorted Squares: [0, 1, 9, 16, 100]