package Leetcode.PrefixSum;

import java.util.HashMap;

/*
 * Problem: LC523 - Continuous Subarray Sum
 * Pattern: Prefix Sum + HashMap
 *
 * Approach:
 * 1. Calculate the running prefix sum.
 * 2. If k != 0, calculate prefixSum % k.
 * 3. If k == 0, use prefixSum directly.
 * 4. Store the first occurrence of each key and index.
 * 5. If the same key appears again with an index difference >= 2,
 *    a valid subarray exists.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */

public class LC523_ContinuousSubarraySum {

    public boolean checkSubarraySum(int[] nums, int k) {

        HashMap<Long, Integer> map = new HashMap<>();
        map.put(0L, -1);

        long prefixSum = 0;

        for (int i = 0; i < nums.length; i++) {

            prefixSum += nums[i];

            long key = (k == 0) ? prefixSum : prefixSum % k;

            if (map.containsKey(key) && i - map.get(key) >= 2) {
                return true;
            }

            map.putIfAbsent(key, i);
        }

        return false;
    }

    public static void main(String[] args) {

        LC523_ContinuousSubarraySum obj =
                new LC523_ContinuousSubarraySum();

        int[] nums1 = {23, 2, 4, 6, 7};
        System.out.println(obj.checkSubarraySum(nums1, 6)); // true

        int[] nums2 = {23, 2, 6, 4, 7};
        System.out.println(obj.checkSubarraySum(nums2, 6)); // true

        int[] nums3 = {1, 2, 3};
        System.out.println(obj.checkSubarraySum(nums3, 0)); // false

        int[] nums4 = {0, 0};
        System.out.println(obj.checkSubarraySum(nums4, 0)); // true
    }
}
//output :-> true
//         true
//         false
//         true