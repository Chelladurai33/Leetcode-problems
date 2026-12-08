class Solution {
    public int minimumAverageDifference(int[] nums) {
        long leftsum = 0;
        long totalsum = 0;
        for (int i = 0; i < nums.length; i++) 
        {
            totalsum += nums[i];
        }
        long min = Long.MAX_VALUE;
        int minind = -1;
        for (int i = 0; i < nums.length; i++) 
        {
            leftsum += nums[i];
            long rightsum = totalsum - leftsum;
            long leftavg = leftsum / (i + 1);
            long rightavg = 0;
            if (i != nums.length - 1) 
            {
                rightavg = rightsum / (nums.length - i - 1);
            }
            long ans = Math.abs(leftavg - rightavg);
            if (ans < min) 
            {
                min = ans;
                minind = i;
            }
        }
        return minind;
    }
}