package Leetcode.Hashing;

/*

Problem: Subarray Sum Equals K (LeetCode 560)

Problem Statement:
Given an integer array and an integer k, find the total number of continuous subarrays whose sum equals k.

Approach: Prefix Sum + HashMap

Algorithm:
1. Create a HashMap to store prefix sum frequencies.
2. Initialize prefixSum = 0 and count = 0.
3. Insert (0, 1) into the HashMap.
4. Traverse the array and update prefixSum.
5. Calculate required = prefixSum - k.
6. Add the frequency of required to count.
7. Update the frequency of the current prefixSum.
8. Return count.

Time Complexity: O(n) average
Space Complexity: O(n)

*/
import java.util.HashMap;
import java.util.Map;

public class LC560_SubarraySumEqualsK {

    public int subarraySum(int[] nums, int k) {

        Map<Integer, Integer> prefixCount = new HashMap<>();

        int prefixSum = 0;
        int count = 0;

        prefixCount.put(0, 1);

        for (int num : nums) {

            prefixSum += num;

            int required = prefixSum - k;
            count += prefixCount.getOrDefault(required, 0);

            prefixCount.put(
                prefixSum,
                prefixCount.getOrDefault(prefixSum, 0) + 1
            );
        }

        return count;
    }

    public static void main(String[] args) {

        LC560_SubarraySumEqualsK obj =
                new LC560_SubarraySumEqualsK();

        int[] nums = {1, 1, 1};
        int k = 2;

        int result = obj.subarraySum(nums, k);

        System.out.println("Number of Subarrays: " + result);
    }
}
//output :->Number of Subarrays: 2