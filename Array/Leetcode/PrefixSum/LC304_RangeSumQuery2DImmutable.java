package Leetcode.PrefixSum;

/*
 * Problem: LC304 - Range Sum Query 2D (Immutable)
 * Pattern: 2D Prefix Sum
 *
 * Approach:
 * 1. Create a prefix matrix with one extra row and column.
 * 2. Precompute the 2D prefix sums using inclusion-exclusion.
 * 3. Answer rectangle queries using four prefix matrix values.
 *
 * Time Complexity:
 * Constructor: O(m * n)
 * sumRegion(): O(1)
 *
 * Space Complexity: O(m * n)
 */

public class LC304_RangeSumQuery2DImmutable {

    private int[][] prefix;

    public LC304_RangeSumQuery2DImmutable(int[][] matrix) {

        int row = matrix.length;
        int col = matrix[0].length;

        prefix = new int[row + 1][col + 1];

        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {

                prefix[i][j] = matrix[i - 1][j - 1]
                        + prefix[i - 1][j]
                        + prefix[i][j - 1]
                        - prefix[i - 1][j - 1];
            }
        }
    }

    public int sumRegion(int row1, int col1, int row2, int col2) {

        return prefix[row2 + 1][col2 + 1]
                - prefix[row1][col2 + 1]
                - prefix[row2 + 1][col1]
                + prefix[row1][col1];
    }

    public static void main(String[] args) {

        int[][] matrix = {
                {3, 0, 1, 4, 2},
                {5, 6, 3, 2, 1},
                {1, 2, 0, 1, 5},
                {4, 1, 0, 1, 7},
                {1, 0, 3, 0, 5}
        };

        LC304_RangeSumQuery2DImmutable obj =
                new LC304_RangeSumQuery2DImmutable(matrix);

        System.out.println(obj.sumRegion(2, 1, 4, 3)); // 8
        System.out.println(obj.sumRegion(1, 1, 2, 2)); // 11
        System.out.println(obj.sumRegion(1, 2, 2, 4)); // 12
    }
}
//output :-> 8
//         11
//         12