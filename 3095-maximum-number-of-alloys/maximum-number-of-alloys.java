
class Solution {
    public int maxNumberOfAlloys(int n, int k, int budget, List<List<Integer>> composition, List<Integer> stock, List<Integer> cost) {
        int maxAlloys = 0;

        for (int i = 0; i < k; i++) {
            long low = 0, high = 1000000000L;
            List<Integer> curr = composition.get(i);

            while (low <= high) {
                long mid = low + (high - low) / 2;
                long totalCost = 0;

                for (int j = 0; j < n; j++) {
                    long required = (long) curr.get(j) * mid;
                    long missing = Math.max(0L, required - stock.get(j));

                    totalCost += missing * cost.get(j);

                    if (totalCost > budget) {
                        break;
                    }
                }

                if (totalCost <= budget) {
                    maxAlloys = (int) Math.max(maxAlloys, mid);
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }
        }

        return maxAlloys;
    }
}
