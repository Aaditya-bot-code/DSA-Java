package Leetcode.Hashing;

import java.util.HashMap;
import java.util.Arrays;

/*
 * Problem: LC350 - Intersection of Two Arrays II
 *
 * Approach: HashMap + Frequency Counting
 *
 * Algorithm:
 * 1. Store the frequency of each element in nums1.
 * 2. Traverse nums2.
 * 3. If an element has frequency greater than zero:
 *    - Add it to the result.
 *    - Decrease its frequency by one.
 * 4. Return only the populated portion of the result array.
 *
 * Time Complexity: O(n + m)
 * Space Complexity: O(n)
 */

public class LC350_IntersectionOfTwoArraysII {

    public int[] intersect(int[] nums1, int[] nums2) {
        int[] result = new int[Math.min(nums1.length, nums2.length)];
        int k = 0;

        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i = 0; i < nums1.length; i++) {
            freq.put(nums1[i], freq.getOrDefault(nums1[i], 0) + 1);
        }

        for (int i = 0; i < nums2.length; i++) {
            if (freq.getOrDefault(nums2[i], 0) > 0) {
                result[k] = nums2[i];
                k++;

                freq.put(nums2[i], freq.get(nums2[i]) - 1);
            }
        }

        return Arrays.copyOf(result, k);
    }

    public static void main(String[] args) {
        LC350_IntersectionOfTwoArraysII solution =
            new LC350_IntersectionOfTwoArraysII();

        int[] nums1 = {1, 2, 2, 1};
        int[] nums2 = {2, 2};

        System.out.println(Arrays.toString(
            solution.intersect(nums1, nums2)
        ));
    }
}
//output :->[2, 2]