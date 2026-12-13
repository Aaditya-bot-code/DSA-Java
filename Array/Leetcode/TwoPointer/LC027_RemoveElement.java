package Leetcode.TwoPointer;

/*
Problem: Remove Element
LeetCode: 27
Difficulty: Easy
Approach: Two Pointers (Same Direction)

Problem Statement:
Given an integer array nums and an integer val, remove all
occurrences of val in-place.

The relative order of the remaining elements may be changed.
Return k, the number of elements that are not equal to val.

The first k positions of nums must contain the elements
that are not equal to val.

Approach:
Use two pointers:
- i traverses the entire array.
- k maintains the position where the next valid element
  should be placed.

Whenever nums[i] is not equal to val, copy it to nums[k]
and increment k.

Algorithm:
1. Initialize k = 0.
2. Traverse the array using i from 0 to n-1.
3. If nums[i] != val:
   a. Assign nums[i] to nums[k].
   b. Increment k.
4. Continue until the entire array is traversed.
5. Return k.

Complexity Analysis:
Time Complexity: O(n) - The array is traversed once.
Space Complexity: O(1) - Modification is performed in-place.
*/

import java.util.Arrays;

public class LC027_RemoveElement {

    public int removeElement(int[] nums, int val) {
        int k = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }

    public static void main(String[] args) {

        LC027_RemoveElement obj = new LC027_RemoveElement();

        int[] nums = {3, 2, 2, 3, 4, 3};
        int val = 3;

        int k = obj.removeElement(nums, val);

        System.out.println("Number of remaining elements: " + k);
        System.out.println("Array after removing elements: "
                + Arrays.toString(Arrays.copyOf(nums, k)));
    }
}

//output:->
/*
Number of remaining elements: 3
Array after removing elements: [2, 2, 4]
 */
