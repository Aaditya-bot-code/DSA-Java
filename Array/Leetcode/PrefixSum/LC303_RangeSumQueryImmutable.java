package Leetcode.PrefixSum;

/*
 * Problem: LC303 - Range Sum Query (Immutable)
 * Pattern: Prefix Sum
 *
 * Approach:
 * 1. Precompute prefix sums during initialization.
 * 2. Answer range queries using prefix[right] - prefix[left - 1].
 * 3. Handle left == 0 separately.
 *
 * Time Complexity:
 * Constructor: O(n)
 * sumRange(): O(1)
 *
 * Space Complexity: O(n)
 */

public class LC303_RangeSumQueryImmutable {

    private int[] prefix;

    public LC303_RangeSumQueryImmutable(int[] nums) {
        prefix = new int[nums.length];
        prefix[0] = nums[0];

        for (int i = 1; i < nums.length; i++) {
            prefix[i] = prefix[i - 1] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        if (left == 0) {
            return prefix[right];
        }

        return prefix[right] - prefix[left - 1];
    }

    public static void main(String[] args) {

        int[] nums = {-2, 0, 3, -5, 2, -1};

        LC303_RangeSumQueryImmutable obj =
                new LC303_RangeSumQueryImmutable(nums);

        System.out.println(obj.sumRange(0, 2)); // 1
        System.out.println(obj.sumRange(2, 5)); // -1
        System.out.println(obj.sumRange(0, 5)); // -3
    }
}
//output :-> 1
//         -1
//         -3