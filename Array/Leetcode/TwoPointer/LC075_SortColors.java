package Leetcode.TwoPointer;

/*
 * Problem: Sort Colors
 * LeetCode: 75
 * Difficulty: Medium
 * Approach: Dutch National Flag Algorithm
 *
 * Problem Statement:
 * Given an array containing only 0, 1 and 2, sort it
 * in-place in the order 0, 1 and 2.
 *
 * Approach:
 * Use three pointers: low, mid and high to divide the
 * array into three sections containing 0s, 1s and 2s.
 *
 * Algorithm:
 * 1. Initialize low = 0, mid = 0 and high = n - 1.
 * 2. If nums[mid] == 0, swap with low and increment both.
 * 3. If nums[mid] == 1, increment mid.
 * 4. If nums[mid] == 2, swap with high and decrement high.
 * 5. Repeat while mid <= high.
 *
 * Complexity:
 * Time: O(n)
 * Space: O(1)
 */

import java.util.Arrays;

public class LC075_SortColors {

    public void sortColors(int[] nums) {

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {

            if (nums[mid] == 0) {
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;

                mid++;
                low++;
            }
            else if (nums[mid] == 1) {
                mid++;
            }
            else {
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;

                high--;
            }
        }
    }

    public static void main(String[] args) {

        LC075_SortColors obj = new LC075_SortColors();

        int[] nums = {2, 0, 2, 1, 1, 0};

        obj.sortColors(nums);

        System.out.println("Sorted Array: " + Arrays.toString(nums));
    }
}


//output :->Sorted Array: [0, 0, 1, 1, 2, 2]