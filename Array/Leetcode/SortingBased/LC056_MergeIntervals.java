package Leetcode.SortingBased;

/*
 * Problem: Merge Intervals
 * LeetCode: 56
 * Difficulty: Medium
 *
 * Problem Statement:
 * Given an array of intervals, merge all overlapping
 * intervals and return the non-overlapping intervals.
 *
 * Approach: Sorting + Greedy
 *
 * Algorithm:
 * 1. Sort intervals by their starting values.
 * 2. Add the first interval to the result list.
 * 3. Traverse the remaining intervals.
 * 4. If the next interval overlaps with the current interval,
 *    merge them by updating the ending value.
 * 5. Otherwise, add the next interval to the result list.
 * 6. Convert the list into a 2D array and return it.
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */
 
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class LC056_MergeIntervals {

    public int[][] merge(int[][] intervals) {

        if (intervals.length == 0) {
            return new int[0][];
        }

        Arrays.sort(intervals,
            (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        result.add(intervals[0]);

        for (int i = 1; i < intervals.length; i++) {

            int[] current = result.get(result.size() - 1);
            int[] next = intervals[i];

            if (next[0] <= current[1]) {
                current[1] = Math.max(current[1], next[1]);
            } else {
                result.add(next);
            }
        }

        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        LC056_MergeIntervals obj = new LC056_MergeIntervals();

        int[][] intervals = {
            {1, 3}, {2, 6}, {8, 10}, {15, 18}
        };

        int[][] result = obj.merge(intervals);

        for (int[] interval : result) {
            System.out.println(Arrays.toString(interval));
        }
    }
}
//output :->[1, 6]
//[8, 10]
//[15, 18]