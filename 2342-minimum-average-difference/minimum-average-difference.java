class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate the sum of the entire array
        for (int num : nums) {
            totalSum += num;
        }

        long prefixSum = 0;
        long minDifference = Long.MAX_VALUE;

        int result = 0;

        for (int i = 0; i < n; i++) {

            prefixSum += nums[i];

            // Average of first i + 1 elements
            long leftAvg = prefixSum / (i + 1);

            // Average of remaining elements
            long rightAvg = 0;

            if (i != n - 1) {
                rightAvg = (totalSum - prefixSum) / (n - i - 1);
            }

            long difference = Math.abs(leftAvg - rightAvg);

            if (difference < minDifference) {
                minDifference = difference;
                result = i;
            }
        }

        return result;
    }
}
