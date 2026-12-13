package Leetcode.TwoPointer;

/*
 * Problem: Two Sum II - Input Array Is Sorted
 * LeetCode: 167
 * Difficulty: Medium
 * Approach: Two Pointers (Opposite Direction)
 *
 * Problem Statement:
 * Given a sorted array, find two numbers whose sum equals
 * the target and return their 1-based indices.
 *
 * Approach:
 * Start pointers at opposite ends. Move left forward if
 * the sum is smaller than target, otherwise move right backward.
 *
 * Algorithm:
 * 1. Initialize left = 0 and right = n - 1.
 * 2. Calculate the sum of both elements.
 * 3. If sum == target, return their 1-based indices.
 * 4. If sum > target, decrement right.
 * 5. If sum < target, increment left.
 * 6. Repeat until the pointers meet.
 *
 * Complexity:
 * Time: O(n)
 * Space: O(1)
 */

import java.util.Arrays;

public class LC167_TwoSumII {

    public int[] twoSum(int[] numbers, int target) {
        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int sum = numbers[left] + numbers[right];

            if (sum == target) {
                return new int[]{left + 1, right + 1};
            }
            else if (sum > target) {
                right--;
            }
            else {
                left++;
            }
        }

        return new int[]{};
    }

    public static void main(String[] args) {

        LC167_TwoSumII obj = new LC167_TwoSumII();

        int[] numbers = {2, 7, 11, 15};
        int target = 9;

        int[] result = obj.twoSum(numbers, target);

        System.out.println("Indices: " + Arrays.toString(result));
    }
}

//output :->Indices: [1, 2]