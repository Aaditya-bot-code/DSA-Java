package Leetcode.Hashing;

import java.util.HashMap;
import java.util.Arrays;

    /*
 * Problem: Two Sum
 * LeetCode: 1
 * Difficulty: Easy
 *
 * Problem Description:
 * Given an array of integers and a target value, return
 * the indices of two numbers whose sum equals the target.
 * Each input has exactly one solution, and the same
 * element cannot be used twice.
 *
 * Approach: HashMap
 *
 * Algorithm:
 * 1. Create a HashMap to store numbers and their indices.
 * 2. Traverse the array.
 * 3. Calculate the difference between target and current element.
 * 4. Check whether the difference exists in the HashMap.
 * 5. If found, return the indices of both elements.
 * 6. Otherwise, store the current number and its index.
 *
 * Important Observation:
 * Instead of searching for the second number repeatedly,
 * use a HashMap to check whether the required difference
 * has already been encountered.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
 
public class LC001_TwoSum {

    public int[] twoSum(int[] nums, int target) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int current = nums[i];
            int difference = target - current;

            if (map.containsKey(difference)) {
                return new int[]{map.get(difference), i};
            } else {
                map.put(nums[i], i);
            }
        }

        return new int[]{};
    }

    public static void main(String[] args) {

        LC001_TwoSum obj = new LC001_TwoSum();

        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = obj.twoSum(nums, target);

        System.out.println("Indices: " + Arrays.toString(result));
    }
}
//output :->Indices: [0, 1]

