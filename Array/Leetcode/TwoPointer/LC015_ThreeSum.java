package Leetcode.TwoPointer;

/*
 * Problem: 3Sum
 * LeetCode: 15
 * Difficulty: Medium
 * Approach: Sorting + Two Pointers
 *
 * Problem Statement:
 * Find all unique triplets in an array whose sum is zero.
 *
 * Approach:
 * Sort the array and fix one element. Use two pointers
 * to find the remaining two elements. Skip duplicates
 * to avoid repeated triplets.
 *
 * Algorithm:
 * 1. Sort the array.
 * 2. Iterate through the array, fixing nums[i].
 * 3. Skip duplicate fixed elements.
 * 4. Initialize left = i + 1 and right = n - 1.
 * 5. Calculate the sum of all three elements.
 * 6. If sum < 0, increment left.
 * 7. If sum > 0, decrement right.
 * 8. If sum == 0, store the triplet and move both pointers.
 * 9. Skip duplicate values and return the result.
 *
 * Complexity:
 * Time: O(n^2)
 * Space: O(1) auxiliary, excluding sorting and output.
 */

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class LC015_ThreeSum {

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (sum < 0) {
                    left++;
                } else if (sum > 0) {
                    right--;
                } else {
                    result.add(Arrays.asList(
                        nums[i], nums[left], nums[right]
                    ));

                    left++;
                    right--;

                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }

                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {

        LC015_ThreeSum obj = new LC015_ThreeSum();

        int[] nums = {-1, 0, 1, 2, -1, -4};

        List<List<Integer>> result = obj.threeSum(nums);

        System.out.println("Unique Triplets: " + result);
    }
}

//output :->Unique Triplets: [[-1, -1, 2], [-1, 0, 1]]