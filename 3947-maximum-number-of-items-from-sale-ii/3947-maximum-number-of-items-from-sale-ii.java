
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        int[] freq = new int[n + 1];

        // Step 1: Count factors
        for (int[] item : items) {
            freq[item[0]]++;

            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Find free item opportunities
        int[] gain = new int[maxFactor + 1];

        for (int i = 1; i <= maxFactor; i++) {
            for (int j = i; j <= maxFactor; j += i) {
                gain[i] += freq[j];
            }

            gain[i]--;
        }

        // Step 3: Sort by price
        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long answer = 0;

        // Step 4: Buy items that provide free copies
        for (int[] item : items) {

            int factor = item[0];
            long price = item[1];

            // Bonus purchases are worthwhile up to 2 * minPrice
            if (price > 2L * minPrice) {
                break;
            }

            long canBuy = Math.min(
                (long) gain[factor],
                remaining / price
            );

            answer += canBuy * 2;
            remaining -= canBuy * price;

            if (remaining < price) {
                break;
            }
        }

        // Step 5: Buy remaining cheapest items
        answer += remaining / minPrice;

        return (int) answer;
    }
}
