class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long min = Long.MAX_VALUE;
        int index = -1;

        long[] prefixSum = new long[n];
        prefixSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            prefixSum[i] = prefixSum[i - 1] + nums[i];
        }

        for (int i = 0; i < n; i++) {
            long x = prefixSum[i] / (i + 1);
            long y;
            if (n - i - 1 == 0) {
                y = 0;
            } else {
                y = (prefixSum[n - 1] - prefixSum[i]) / (n - i - 1);
            }

            long difference = Math.abs(x - y);
            if (difference < min) {
                min = difference;
                index = i;
            }
        }

        return index;
    }
}