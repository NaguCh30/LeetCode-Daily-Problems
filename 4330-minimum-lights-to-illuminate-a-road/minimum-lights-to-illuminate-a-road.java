class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Calculate illumination using difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int active = 0;
        int uncovered = 0;

        // Identify uncovered continuous segments
        for (int i = 0; i < n; i++) {
            active += diff[i];

            if (active == 0) {
                uncovered++;
            } else {
                count += (uncovered + 2) / 3;
                uncovered = 0;
            }
        }

        // Handle the final uncovered segment
        count += (uncovered + 2) / 3;

        return count;
    }
}
