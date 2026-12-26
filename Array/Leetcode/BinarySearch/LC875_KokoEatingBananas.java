package Leetcode.BinarySearch;

/*
 * Problem: Koko Eating Bananas
 * LeetCode: 875
 * Difficulty: Medium
 *
 * Problem Statement:
 * Given piles of bananas and h hours, find the minimum
 * eating speed k such that Koko can finish all bananas
 * within h hours.
 *
 * Approach: Binary Search on Answer
 *
 * Algorithm:
 * 1. Initialize left = 1 and right = maximum pile size.
 * 2. Calculate mid as the possible eating speed.
 * 3. Calculate total hours required for this speed.
 * 4. If hours > h, increase the eating speed.
 * 5. Otherwise, store mid as a possible answer
 *    and search for a smaller speed.
 * 6. Repeat until left > right.
 * 7. Return the minimum valid eating speed.
 *
 * Time Complexity: O(n * log m)
 * Space Complexity: O(1)
 *
 * Where:
 * n = Number of piles
 * m = Maximum pile size
 */

public class LC875_KokoEatingBananas {

    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = piles[0];

        for (int i = 1; i < piles.length; i++) {
            if (right < piles[i]) {
                right = piles[i];
            }
        }

        int ans = right;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            long hours = 0;

            for (int pile : piles) {
                hours += (pile + (long) mid - 1) / mid;
            }

            if (hours > h) {
                left = mid + 1;
            } else {
                ans = mid;
                right = mid - 1;
            }
        }

        return ans;
    }

    public static void main(String[] args) {
        LC875_KokoEatingBananas obj =
                new LC875_KokoEatingBananas();

        int[] piles = {3, 6, 7, 11};
        int h = 8;

        System.out.println(obj.minEatingSpeed(piles, h));
    }
}
//output :->4