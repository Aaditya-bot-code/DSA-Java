package Leetcode.Hashing;

/*

Problem: Majority Element (LeetCode 169)

Problem Statement:
Given an array of size n, find the element that appears more than n/2 times.

Approach: Boyer-Moore Voting Algorithm

Algorithm:
1. Initialize candidate = 0 and count = 0.
2. Traverse the array.
3. If count is 0, select the current element as candidate.
4. If the current element equals candidate, increment count.
5. Otherwise, decrement count.
6. Return the candidate.

Time Complexity: O(n)
Space Complexity: O(1)

*/
public class LC169_MajorityElement {

    public int majorityElement(int[] nums) {

        int candidate = 0;
        int count = 0;

        for (int num : nums) {

            if (count == 0) {
                candidate = num;
                count++;
            }
            else if (candidate == num) {
                count++;
            }
            else {
                count--;
            }
        }

        return candidate;
    }

    public static void main(String[] args) {

        LC169_MajorityElement obj = new LC169_MajorityElement();

        int[] nums = {2, 2, 1, 1, 1, 2, 2};

        int result = obj.majorityElement(nums);

        System.out.println("Majority Element: " + result);
    }
}
//outptu :->Majority Element: 2