package Leetcode.Hashing;

/*
 * Problem: LC137 - Single Number II
 *
 * Approach: Bit Manipulation + Bit Counting
 *
 * Algorithm:
 * 1. Iterate through all 32 bit positions.
 * 2. Count how many numbers have the current bit set.
 * 3. If count % 3 == 1, set that bit in the result.
 * 4. Return the unique number.
 *
 * Time Complexity: O(32 * n) = O(n)
 * Space Complexity: O(1)
 */

public class LC137_SingleNumberII {

    public int singleNumber(int[] nums) {
        int result = 0;

        for (int i = 0; i < 32; i++) {
            int count = 0;

            for (int num : nums) {
                if ((num & (1 << i)) != 0) {
                    count++;
                }
            }

            if (count % 3 == 1) {
                result = result | (1 << i);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        LC137_SingleNumberII solution = new LC137_SingleNumberII();

        int[] nums = {2, 2, 3, 2};

        System.out.println(solution.singleNumber(nums));
    }
}
//output :->3
