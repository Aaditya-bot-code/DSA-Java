package Leetcode.Hashing;

/*

Problem: Single Number (LeetCode 136)

Problem Statement:
Given a non-empty array where every element appears twice except one, find the element that appears only once.

Approach: Bit Manipulation (XOR)

Algorithm:
1. Initialize result = 0.
2. Traverse the array.
3. XOR each element with result.
4. Duplicate elements cancel each other.
5. Return the remaining value.

Time Complexity: O(n)
Space Complexity: O(1)

*/

public class LC136_SingleNumber {

    public int singleNumber(int[] nums) {

        int result = 0;

        for (int num : nums) {
            result = result ^ num;
        }

        return result;
    }

    public static void main(String[] args) {

        LC136_SingleNumber obj = new LC136_SingleNumber();

        int[] nums = {4, 1, 2, 1, 2};

        int result = obj.singleNumber(nums);

        System.out.println("Single Number: " + result);
    }
}
//output :->Single Number: 4