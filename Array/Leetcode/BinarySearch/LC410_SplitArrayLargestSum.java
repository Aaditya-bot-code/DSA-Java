package Leetcode.BinarySearch;

/*
 * Problem: Split Array Largest Sum (LeetCode 410)
 *
 * Approach:
 * Binary Search on Answer + Greedy.
 *
 * Search for the minimum possible largest subarray sum.
 * Use isPossible() to check whether the array can be
 * split into at most k subarrays within the given limit.
 *
 * Time Complexity: O(n * log(sum(nums)))
 * Space Complexity: O(1)
 */

public class LC410_SplitArrayLargestSum {

    public int splitArray(int[] nums, int k) {
        int low = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (low < nums[i]) {
                low = nums[i];
            }
        }

        int high = 0;
        for (int num : nums) {
            high += num;
        }

        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isPossible(nums, k, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public boolean isPossible(int nums[], int k, int mid) {
        int count = 1;
        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            if (sum + nums[i] <= mid) {
                sum += nums[i];
            } else {
                sum = nums[i];
                count++;
            }
        }

        return count <= k;
    }

    public static void main(String[] args) {
        LC410_SplitArrayLargestSum obj =
                new LC410_SplitArrayLargestSum();

        int[] nums = {7, 2, 5, 10, 8};
        int k = 2;

        System.out.println(obj.splitArray(nums, k));
    }
}
//output :->18