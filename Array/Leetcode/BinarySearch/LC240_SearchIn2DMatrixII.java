package Leetcode.BinarySearch;

/*
 * Problem: Search a 2D Matrix II (LeetCode 240)
 *
 * Approach:
 * Staircase Search.
 *
 * Start from the top-right corner.
 * If the current element is smaller than target,
 * move down. Otherwise, move left.
 *
 * Time Complexity: O(m + n)
 * Space Complexity: O(1)
 */

public class LC240_SearchIn2DMatrixII {

    public boolean searchMatrix(int[][] matrix, int target) {
        int row = 0;
        int col = matrix[0].length - 1;

        while (row < matrix.length && col >= 0) {
            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] < target) {
                row++;
            } else {
                col--;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        LC240_SearchIn2DMatrixII obj = new LC240_SearchIn2DMatrixII();

        int[][] matrix = {
            {1, 4, 7, 11, 15},
            {2, 5, 8, 12, 19},
            {3, 6, 9, 16, 22},
            {10, 13, 14, 17, 24},
            {18, 21, 23, 26, 30}
        };

        int target = 5;

        System.out.println(obj.searchMatrix(matrix, target));
    }
}
//output :->true