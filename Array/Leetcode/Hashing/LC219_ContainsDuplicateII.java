package Leetcode.Hashing;

/*

Problem: Contains Duplicate II (LeetCode 219)

Problem Statement:
Given an integer array and an integer k, check whether there are two equal elements whose indices differ by at most k.

Approach: HashMap + Index Tracking

Algorithm:
1. Create a HashMap to store elements and their latest indices.
2. Traverse the array.
3. If the element already exists, calculate the index difference.
4. If the difference is <= k, return true.
5. Otherwise, update its latest index.
6. Return false if no valid pair is found.

Time Complexity: O(n) average
Space Complexity: O(n)

*/

import java.util.HashMap;

public class LC219_ContainsDuplicateII {

    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            if (map.containsKey(nums[i]) &&
                i - map.get(nums[i]) <= k) {

                return true;
            }

            map.put(nums[i], i);
        }

        return false;
    }

    public static void main(String[] args) {

        LC219_ContainsDuplicateII obj =
                new LC219_ContainsDuplicateII();

        int[] nums = {1, 2, 3, 1};
        int k = 3;

        boolean result = obj.containsNearbyDuplicate(nums, k);

        System.out.println("Contains Nearby Duplicate: " + result);
    }
}
//output :->Contains Nearby Duplicate: true