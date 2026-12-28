package Leetcode.BinarySearch;

/*
 * Problem: LC1011 - Capacity To Ship Packages Within D Days
 *
 * Approach:
 * Binary Search on Answer + Greedy
 *
 * Algorithm:
 * 1. Set low to the maximum package weight.
 * 2. Set high to the sum of all package weights.
 * 3. Apply binary search to find the minimum valid capacity.
 * 4. Use isPossible() to check whether all packages can
 *    be shipped within the given number of days.
 * 5. If possible, store the answer and search left.
 *    Otherwise, search right.
 *
 * Time Complexity: O(n * log S)
 * Space Complexity: O(1)
 * (S = sum of all package weights)
 */

public class LC1011_CapacityToShipPackagesWithinDays {

    public int shipWithinDays(int[] weights, int days) {
        int low = weights[0];
        int high = 0;

        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        int ans = high;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (isPossible(weights, days, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return ans;
    }

    public boolean isPossible(int[] weights, int days, int capacity) {
        int count = 1;
        int sum = 0;

        for (int weight : weights) {
            if (sum + weight <= capacity) {
                sum += weight;
            } else {
                sum = weight;
                count++;
            }
        }

        return count <= days;
    }

    public static void main(String[] args) {
        LC1011_CapacityToShipPackagesWithinDays solution =
            new LC1011_CapacityToShipPackagesWithinDays();

        int[] weights = {1,2,3,4,5,6,7,8,9,10};
        int days = 5;

        System.out.println(
            solution.shipWithinDays(weights, days)
        );
    }
}
//output :->15
