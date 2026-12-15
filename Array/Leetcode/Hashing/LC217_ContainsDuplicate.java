package Leetcode.Hashing;
/*

Problem: Contains Duplicate (LeetCode 217)

Problem Statement:
Given an integer array, return true if any value appears at least twice; otherwise, return false.

Approach: HashMap (Frequency Tracking)

Algorithm:
1. Create a HashMap to store elements.
2. Traverse the array.
3. If the element is absent, insert it with frequency 1.
4. If it is already present, return true.
5. If traversal completes, return false.

Time Complexity: O(n) average
Space Complexity: O(n)

*/

import java.util.HashMap;

public class LC217_ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {

        HashMap<Integer, Integer> frequency = new HashMap<>();

        for (int num : nums) {

            if (!frequency.containsKey(num)) {
                frequency.put(num, 1);
            } else {
                if (frequency.get(num) == 1) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {

        LC217_ContainsDuplicate obj = new LC217_ContainsDuplicate();

        int[] nums = {1, 2, 3, 1};

        boolean result = obj.containsDuplicate(nums);

        System.out.println("Contains Duplicate: " + result);
    }
}
//output :->Contains Duplicate: true