package Leetcode.SortingBased;

/*
 * Problem: Merge Sorted Array
 * LeetCode: 88
 * Difficulty: Easy
 *
 * Problem Statement:
 * Merge two sorted arrays into nums1 in non-decreasing order.
 * nums1 has enough extra space to hold all elements of nums2.
 *
 * Approach: Backward Two Pointers
 *
 * Algorithm:
 * 1. Initialize pointers at the last valid elements of both arrays.
 * 2. Start filling nums1 from its last index.
 * 3. Compare the elements at both pointers.
 * 4. Place the larger element at the current position.
 * 5. Move the corresponding pointer backward.
 * 6. Continue until all elements of nums2 are placed.
 *
 * Time Complexity: O(m + n)
 * Space Complexity: O(1)
 */

import java.util.Arrays;

public class LC088_MergeSortedArray {

    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int k = m + n - 1;

        while (j >= 0) {
            if (i >= 0 && nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                i--;
            } else {
                nums1[k] = nums2[j];
                j--;
            }
            k--;
        }
    }

    public static void main(String[] args) {
        LC088_MergeSortedArray obj = new LC088_MergeSortedArray();

        int[] nums1 = {1, 2, 3, 0, 0, 0};
        int[] nums2 = {2, 5, 6};

        obj.merge(nums1, 3, nums2, 3);

        System.out.println(Arrays.toString(nums1));
    }
}
//output :->[1, 2, 2, 3, 5, 6]