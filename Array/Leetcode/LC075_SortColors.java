package Leetcode;

public class LC075_SortColors {

    /*
 * Problem: Sort Colors
 * LeetCode: 75
 * Difficulty: Medium
 *
 * Problem Description:
 * Given an array containing only 0, 1 and 2,
 * sort the array in-place so that elements of the
 * same color are grouped together in the order 0, 1, 2.
 *
 * Approach: Dutch National Flag Algorithm
 *
 * Algorithm:
 * 1. Initialize three pointers: low, mid and high.
 * 2. If nums[mid] == 0, swap it with nums[low].
 *    Increment both low and mid.
 * 3. If nums[mid] == 1, increment mid.
 * 4. If nums[mid] == 2, swap it with nums[high].
 *    Decrement high.
 * 5. Repeat while mid <= high.
 *
 * Important Observation:
 * After swapping with high, mid must not be incremented
 * because the incoming element is still unprocessed.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
    public void sortColors(int[] nums) {

        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {

            if (nums[mid] == 0) {
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;

                mid++;
                low++;
            }
            else if (nums[mid] == 1) {
                mid++;
            }
            else {
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;

                high--;
            }
        }
    }
}
