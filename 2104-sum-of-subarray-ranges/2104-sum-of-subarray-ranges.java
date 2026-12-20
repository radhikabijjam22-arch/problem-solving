class Solution {
    public long subArrayRanges(int[] nums) {
        long sum=0;
        for(int i=0;i<nums.length;i++)
        {
            long longest=nums[i];
            long smallest=nums[i];
            for(int j=i;j<nums.length;j++)
            {
                if(longest<nums[j])
                {
                    longest=nums[j];
                }
                if(nums[j]<smallest)
                {
                    smallest=nums[j];
                }
                sum+=longest-smallest;
            }
        }
        return sum;
    }
}