package Leetcode;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

/*
 * Problem: 3Sum
 * LeetCode: 15
 * Difficulty: Medium
 *
 * Problem Description:
 * Find all unique triplets in the array whose sum is zero.
 *
 * Approach:
 * Sorting + Two Pointers
 *
 * Algorithm:
 * 1. Sort the array.
 * 2. Iterate through the array using index i as the fixed element.
 * 3. Skip duplicate values of nums[i].
 * 4. Initialize left = i + 1 and right = nums.length - 1.
 * 5. Calculate the sum of the three elements.
 * 6. If sum < 0, increment left.
 * 7. If sum > 0, decrement right.
 * 8. If sum == 0:
 *    - Add the triplet to the result.
 *    - Move both pointers.
 *    - Skip duplicate values to avoid repeated triplets.
 * 9. Return the result.
 *
 * Important Observation:
 * Sorting allows the Two Pointers technique to find valid
 * triplets efficiently. Skipping duplicates ensures unique results.
 *
 * Time Complexity: O(n^2)
 * Auxiliary Space Complexity: O(1), excluding sorting and output.
 */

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
}
