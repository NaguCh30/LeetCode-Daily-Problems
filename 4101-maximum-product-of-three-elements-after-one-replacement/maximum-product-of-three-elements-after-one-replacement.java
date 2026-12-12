import java.util.*;

class Solution {
    public long maxProduct(int[] nums) {

        int n = nums.length;

        // Sort the array
        Arrays.sort(nums);

        // Find the two largest absolute values
        long max1 = 0;
        long max2 = 0;

        for (int num : nums) {

            long abs = Math.abs((long) num);

            if (abs >= max1) {
                max2 = max1;
                max1 = abs;
            }
            else if (abs > max2) {
                max2 = abs;
            }
        }

        // Case 1: Replacement is included in the triplet
        long ans = 100000L * max1 * max2;

        // Case 2: Replacement is outside the selected triplet
        if (n >= 4) {

            long product1 = 1L * nums[n - 1]
                                * nums[n - 2]
                                * nums[n - 3];

            long product2 = 1L * nums[n - 1]
                                * nums[0]
                                * nums[1];

            ans = Math.max(ans, Math.max(product1, product2));
        }

        return ans;
    }
}
