
package Leetcode;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class LC056_MergeIntervals {

    /*
 * Problem: Merge Intervals
 * LeetCode: 56
 * Difficulty: Medium
 *
 * Problem Description:
 * Given an array of intervals, merge all overlapping
 * intervals and return an array of non-overlapping intervals.
 *
 * Approach: Sorting + Merging
 *
 * Algorithm:
 * 1. Sort intervals based on their starting values.
 * 2. Add the first interval to the result list.
 * 3. Traverse the remaining intervals.
 * 4. If the next interval overlaps with the current interval,
 *    merge them by updating the ending value.
 * 5. Otherwise, add the next interval separately.
 * 6. Convert the result list into a 2D array.
 *
 * Important Observation:
 * After sorting, overlapping intervals appear consecutively.
 * Two intervals overlap when next[0] <= current[1].
 *
 * Time Complexity: O(n log n)
 * Space Complexity: O(n)
 */
    public int[][] merge(int[][] intervals) {

        Arrays.sort(intervals,
            (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> result = new ArrayList<>();

        if (intervals.length == 0) {
            return new int[0][];
        }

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
}
