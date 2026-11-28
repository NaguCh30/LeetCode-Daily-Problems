class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Find minimum price and maximum factor
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Count frequency of factors
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 3: Calculate gain for every factor
        int[] gain = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            for (int j = i; j <= n; j += i) {
                gain[i] += freq[j];
            }

            gain[i]--;
        }

        // Step 4: Sort items by price
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long remaining = budget;
        long ans = 0;

        // Step 5: Purchase bonus-generating copies
        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                break;
            }

            int available = gain[factor];

            if (available == 0) {
                continue;
            }

            long canBuy = Math.min(
                available,
                remaining / price
            );

            ans += canBuy * 2;

            remaining -= canBuy * price;
        }

        // Step 6: Purchase ordinary copies
        ans += remaining / minPrice;

        return (int) ans;
    }
}