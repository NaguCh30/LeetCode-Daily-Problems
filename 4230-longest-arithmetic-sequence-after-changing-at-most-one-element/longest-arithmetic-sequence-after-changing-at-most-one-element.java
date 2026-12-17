class Solution {
    public int longestArithmetic(int[] nums) {

        int n = nums.length;

        if (n <= 2) {
            return n;
        }

        int m = n - 1;

        // Build difference array
        long[] diff = new long[m];

        for (int i = 0; i < m; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        // left[i]: Equal consecutive differences ending at i
        int[] left = new int[m];
        left[0] = 1;

        for (int i = 1; i < m; i++) {
            if (diff[i] == diff[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // right[i]: Equal consecutive differences starting at i
        int[] right = new int[m];
        right[m - 1] = 1;

        for (int i = m - 2; i >= 0; i--) {
            if (diff[i] == diff[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        // Find longest sequence without middle modification
        int maxRun = 0;

        for (int i = 0; i < m; i++) {
            maxRun = Math.max(maxRun, left[i]);
        }

        int ans;

        if (maxRun == m) {
            ans = n;
        } else {
            ans = maxRun + 2;
        }

        // Try modifying every middle element
        for (int i = 1; i < n - 1; i++) {

            long gap = (long) nums[i + 1] - nums[i - 1];

            // Replacement must be an integer
            if (gap % 2 != 0) {
                continue;
            }

            long d = gap / 2;

            int leftCount = 0;
            int rightCount = 0;

            // Extend towards left
            if (i >= 2 && diff[i - 2] == d) {
                leftCount = left[i - 2];
            }

            // Extend towards right
            if (i + 1 < m && diff[i + 1] == d) {
                rightCount = right[i + 1];
            }

            int current = 3 + leftCount + rightCount;

            ans = Math.max(ans, current);
        }

        return ans;
    }
}
