package Leetcode.PrefixSum;

/*
 * Problem: Contiguous Array
 * LeetCode: 525
 * Difficulty: Medium
 *
 * Problem Statement:
 * Find the maximum length of a contiguous subarray
 * containing an equal number of 0s and 1s.
 *
 * Approach: Prefix Sum + HashMap
 *
 * Algorithm:
 * 1. Treat 0 as -1 and 1 as +1.
 * 2. Maintain a running balance.
 * 3. Store the first occurrence of each balance in a HashMap.
 * 4. If the same balance appears again, the subarray
 *    between those indices has an equal number of 0s and 1s.
 * 5. Update the maximum subarray length.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

import java.util.HashMap;
import java.util.Map;

public class LC525_ContiguousArray {

    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstIndex = new HashMap<>();

        firstIndex.put(0, -1);

        int balance = 0;
        int maxLength = 0;

        for (int i = 0; i < nums.length; i++) {

            if (nums[i] == 0) {
                balance--;
            } else {
                balance++;
            }

            if (firstIndex.containsKey(balance)) {
                maxLength = Math.max(
                    maxLength, i - firstIndex.get(balance)
                );
            } else {
                firstIndex.put(balance, i);
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        LC525_ContiguousArray obj = new LC525_ContiguousArray();

        int[] nums = {0, 1, 0, 1, 1, 0};

        System.out.println(obj.findMaxLength(nums));
    }
}
//output :->6