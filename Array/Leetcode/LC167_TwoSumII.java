package Leetcode;

class LC167TwoSumII {
    /*
 * Problem: Two Sum II - Input Array Is Sorted
 * LeetCode: 167
 * Difficulty: Medium
 *
 * Problem Description:
 * Find two numbers in a sorted array whose sum equals the target.
 * Return their 1-based indices.
 *
 * Approach:
 * Two Pointers (Opposite Direction)
 *
 * Algorithm:
 * 1. Initialize left at index 0 and right at the last index.
 * 2. Calculate the sum of the elements at both pointers.
 * 3. If the sum equals the target, return their 1-based indices.
 * 4. If the sum is greater than the target, move right leftward.
 * 5. If the sum is smaller than the target, move left rightward.
 * 6. Continue until the pointers meet.
 *
 * Important Observation:
 * Since the array is sorted:
 * - A larger sum requires moving the right pointer left.
 * - A smaller sum requires moving the left pointer right.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
    public int[] twoSum(int[] numbers, int target) {
       int left = 0;
       int right = numbers.length - 1;
       while(left < right)
       {
        int sum = numbers[left] + numbers[right];
        if(sum == target)
        {
            return new int[]{left + 1, right + 1};
        }
        else if(sum > target)
        {
            right--;
        }
        else{
            left++;
        }
       }
       return new int[]{};

    }
}