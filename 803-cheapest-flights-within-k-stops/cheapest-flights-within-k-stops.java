class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] prices = new int[n];
        Arrays.fill(prices, Integer.MAX_VALUE);
        prices[src] = 0;

        // k stops means at most k + 1 flights, so k + 1 rounds
        for (int round = 0; round <= k; round++) {
            int[] temp = prices.clone();         // write here, read from 'prices'

            for (int[] f : flights) {
                int from = f[0], to = f[1], cost = f[2];

                if (prices[from] == Integer.MAX_VALUE) {
                    continue;                    // 'from' isn't reachable yet
                }
                if (prices[from] + cost < temp[to]) {
                    temp[to] = prices[from] + cost;
                }
            }

            prices = temp;                       // this round is done
        }

        return prices[dst] == Integer.MAX_VALUE ? -1 : prices[dst];
    }
}