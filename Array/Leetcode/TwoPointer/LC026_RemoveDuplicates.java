package Leetcode.TwoPointer;

import java.util.Arrays;

/*
Problem: Remove Duplicates from Sorted Array
LeetCode: 26
Difficulty: Easy
Approach: Two Pointers (Same Direction)

Problem Statement:
Given an integer array nums sorted in non-decreasing order,
remove the duplicates in-place so that each unique element
appears only once.

Maintain the relative order of the elements and return the
number of unique elements (k).

The first k positions of nums should contain the unique elements.

Approach:
Use two pointers:
- i points to the position of the last unique element.
- j scans the array to find the next unique element.

Whenever nums[j] differs from nums[i], increment i and
place nums[j] at the new position of i.

Algorithm:
1. Initialize i = 0.
2. Start j from index 1 and traverse the array.
3. If nums[j] != nums[i]:
   a. Increment i.
   b. Assign nums[j] to nums[i].
4. Continue until the array is completely traversed.
5. Return i + 1 as the number of unique elements.

Complexity Analysis:
Time Complexity: O(n) - The array is traversed once.
Space Complexity: O(1) - Modification is done in-place.
*/

public class LC026_RemoveDuplicates {

    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;

        int i = 0;

        for (int j = 1; j < nums.length; j++) {
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }

        return i + 1;
    }

    public static void main(String[] args) {

        LC026_RemoveDuplicates obj = new LC026_RemoveDuplicates();

        int[] nums = {1, 1, 2, 2, 3, 4, 4};

        int k = obj.removeDuplicates(nums);

        System.out.println("Number of unique elements: " + k);
        System.out.println("Array after removing duplicates: "
                + Arrays.toString(Arrays.copyOf(nums, k)));
    }
}

//output:->
/* 
Number of unique elements: 4
Array after removing duplicates: [1, 2, 3, 4]
*/
