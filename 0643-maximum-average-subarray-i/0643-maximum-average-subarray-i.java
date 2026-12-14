class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int first = 0;
        int last = k - 1;
        double maxAvg = Integer.MIN_VALUE;
        double sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }
        double avg = sum / k;
        maxAvg = Math.max(avg, maxAvg);
        while (last < nums.length - 1) {
            sum = sum - nums[first];
            first++;
            last++;
            sum = sum + nums[last];
            avg = sum / k;
            maxAvg = Math.max(avg, maxAvg);

        }
        return maxAvg;
    }
}