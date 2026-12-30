package Leetcode.KadaneAlgorithm;

/*
 * Problem: K-Concatenation Maximum Sum
 * LeetCode: 1191
 *
 * Approach:
 * 1. Use Kadane's Algorithm on one copy if k = 1,
 *    otherwise use two concatenated copies.
 * 2. If k <= 2, the Kadane result is the answer.
 * 3. If k > 2, calculate the maximum prefix sum,
 *    maximum suffix sum, and total array sum.
 * 4. Combine the prefix, complete middle copies,
 *    and suffix to find the maximum possible sum.
 * 5. Compare this result with the two-copy Kadane result.
 * 6. Return the answer modulo 10^9 + 7.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */

public class LC1191_KConcatenationMaxSum {

    public int kConcatenationMaxSum(int[] arr, int k) {
        int limit = (k == 1) ? arr.length : 2 * arr.length;

        long maxEndingHere = 0;
        long maxSubarraySum = 0;

        for (int i = 0; i < limit; i++) {
            int num = arr[i % arr.length];

            maxEndingHere = Math.max(maxEndingHere + num, num);
            maxSubarraySum = Math.max(maxEndingHere, maxSubarraySum);
        }

        long answer = 0;

        if (k <= 2) {
            answer = maxSubarraySum;
        } else {
            long totalSum = 0;
            long prefixSum = 0;
            long suffixSum = 0;

            long maxPrefixSum = 0;
            long maxSuffixSum = 0;

            for (int i = 0; i < arr.length; i++) {
                totalSum += arr[i];

                prefixSum += arr[i];
                maxPrefixSum = Math.max(maxPrefixSum, prefixSum);
            }

            for (int i = arr.length - 1; i >= 0; i--) {
                suffixSum += arr[i];
                maxSuffixSum = Math.max(maxSuffixSum, suffixSum);
            }

            answer = Math.max(
                maxSubarraySum,
                maxPrefixSum
                    + Math.max(0L, (long) (k - 2) * totalSum)
                    + maxSuffixSum
            );
        }

        return (int) (answer % 1_000_000_007);
    }

    public static void main(String[] args) {
        LC1191_KConcatenationMaxSum solution = new LC1191_KConcatenationMaxSum();

        int[] arr = {1, 2};

        System.out.println(solution.kConcatenationMaxSum(arr, 3));
    }
}
//output :->9