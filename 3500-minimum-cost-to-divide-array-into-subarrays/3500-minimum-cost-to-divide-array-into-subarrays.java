class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n=nums.length;
        long[] pn=new long[n];
        long[] pc=new long[n];
        pn[0]=nums[0];
        pc[0]=cost[0];
        for(int i=1;i<n;i++)
        {
            pn[i]=pn[i-1]+nums[i];
            pc[i]=pc[i-1]+cost[i];
        }
        long[] dp=new long[n];
        for(int i=0;i<n;i++)
        {
            dp[i]=Long.MAX_VALUE;;
        }
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=i;j++)
            {
                long leftc=(j-1>=0)?pc[j-1]:0;
                long prev=(j-1>=0)?dp[j-1]:0;
                long current=prev+pn[i]*(pc[i]-leftc)+(long)k*(pc[n-1]-leftc);
                dp[i]=Math.min(dp[i],current);
            }
        }
        return dp[n-1];
    }
}