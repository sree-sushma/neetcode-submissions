class Solution {
    public int maxProfit(int[] prices) {
        int low = 0;

        int bp = prices[0];
        int sp = 0;
        int max = 0;

        for (int i = 0; i < prices.length; i++) {
            // for each number we find the next highest and store the diff, return max

            if (prices[i] > bp) {
                sp = prices[i];
                int diff = sp - bp;
                if (diff > max) {
                    max = diff;
                }

            } else {
                bp = prices[i];
            }
        }
        return max;
    }
}
