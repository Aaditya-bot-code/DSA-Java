package Leetcode.Hashing;

/*

Problem: Top K Frequent Elements (LeetCode 347)

Problem Statement:
Given an integer array and an integer k, return the k most frequent elements.

Approach: HashMap + PriorityQueue (Max Heap)

Algorithm:
1. Create a HashMap to store element frequencies.
2. Count the frequency of each element.
3. Create a PriorityQueue that prioritizes elements with higher frequencies.
4. Insert all unique elements into the PriorityQueue.
5. Extract the top k elements.
6. Return the result array.

Time Complexity: O(n + m log m)
Space Complexity: O(m)

Where:
n = Number of array elements
m = Number of unique elements

*/

import java.util.*;

public class LC347_TopKFrequentElements {

    public int[] topKFrequent(int[] nums, int k) {

        HashMap<Integer, Integer> map = new HashMap<>();

        PriorityQueue<Integer> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(map.get(b), map.get(a))
        );

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (int num : map.keySet()) {
            pq.add(num);
        }

        int[] ans = new int[k];

        for (int i = 0; i < k; i++) {
            ans[i] = pq.poll();
        }

        return ans;
    }

    public static void main(String[] args) {

        LC347_TopKFrequentElements obj =
                new LC347_TopKFrequentElements();

        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;

        int[] result = obj.topKFrequent(nums, k);

        System.out.println("Top K Frequent: " + Arrays.toString(result));
    }
}
//output :->Top K Frequent: [1, 2]