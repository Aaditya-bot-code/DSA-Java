package Leetcode.BinarySearch;

/*
 * Problem: Search a 2D Matrix (LeetCode 74)
 *
 * Approach:
 * Treat the 2D matrix as a sorted 1D array.
 * Use binary search and convert the 1D mid index
 * into 2D row and column indices.
 *
 * Time Complexity: O(log(m * n))
 * Space Complexity: O(1)
 */

public class LC074_SearchIn2DMatrix {

    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length;
        int n = matrix[0].length;

        int low = 0;
        int high = m * n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int row = mid / n;
            int col = mid % n;

            if (matrix[row][col] == target) {
                return true;
            } else if (matrix[row][col] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        LC074_SearchIn2DMatrix obj = new LC074_SearchIn2DMatrix();

        int[][] matrix = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };

        int target = 3;

        System.out.println(obj.searchMatrix(matrix, target));
    }
}
//output :->true