package Leetcode.Hashing;

import java.util.HashMap;

/*
 * Problem: 4Sum II (LeetCode 454)
 *
 * Statement:
 * Given four integer arrays, find the number of tuples
 * (i, j, k, l) such that:
 * nums1[i] + nums2[j] + nums3[k] + nums4[l] == 0.
 *
 * Approach:
 * Use HashMap to store the frequency of pair sums
 * from the first two arrays.
 * For every pair from the remaining two arrays,
 * find its complementary sum in the HashMap.
 *
 * Algorithm:
 * 1. Calculate all pair sums of nums1 and nums2.
 * 2. Store each sum and its frequency in a HashMap.
 * 3. Traverse all pairs from nums3 and nums4.
 * 4. Calculate the complementary sum -(k + l).
 * 5. Add its frequency from the HashMap to count.
 * 6. Return count.
 *
 * Time Complexity: O(n^2)
 * Space Complexity: O(n^2)
 */

public class LC454_4SumII {

    public int fourSumCount(int[] nums1, int[] nums2,
                            int[] nums3, int[] nums4) {

        HashMap<Integer, Integer> map = new HashMap<>();
        int count = 0;

        for (int i : nums1) {
            for (int j : nums2) {
                int sum = i + j;
                map.put(sum, map.getOrDefault(sum, 0) + 1);
            }
        }

        for (int k : nums3) {
            for (int l : nums4) {
                int target = -(k + l);
                count += map.getOrDefault(target, 0);
            }
        }

        return count;
    }

    public static void main(String[] args) {

        LC454_4SumII solution = new LC454_4SumII();

        int[] nums1 = {1, 2};
        int[] nums2 = {-2, -1};
        int[] nums3 = {-1, 2};
        int[] nums4 = {0, 2};

        System.out.println(
            solution.fourSumCount(nums1, nums2, nums3, nums4)
        );
    }
}
//output :->2