class Solution {
    public int longestSubarray(int[] nums) {
        if(nums.length<=1)return nums.length;
        int[] prefix = new int[nums.length];
        int[] suffix = new int[nums.length];
        int max =1;
        prefix[0] = 1;
        suffix[nums.length-1]=1;
        for(int i=1;i<nums.length;i++)
        {
            if(nums[i]>=nums[i-1])
            {
                prefix[i] = prefix[i-1]+1;
                if(max<prefix[i]) max = prefix[i];
            }
            else    prefix[i]=1;
        }
        for(int i=nums.length-2;i>=0;i--)
        {
            if(nums[i]<=nums[i+1]){
                suffix[i] = suffix[i+1]+1;
                if(max<suffix[i]) max = suffix[i];}
            else suffix[i] = 1;
        }
        max = Math.max(suffix[1]+1,max);
        max = Math.max(prefix[nums.length-2]+1,max);
        for(int i=1;i<nums.length-1;i++)
        {
            if(nums[i-1]<=nums[i+1])
                max = Math.max(max,prefix[i-1]+suffix[i+1]+1);
            else
                max = Math.max(max,Math.max(prefix[i-1]+1,suffix[i+1]+1));
        }
        return max;
    }
}
