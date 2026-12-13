class Solution {
    public int minimumAverageDifference(int[] nums) {
        long []prefix = new long[nums.length];
        prefix[0]=nums[0];
        for(int i=1;i<nums.length;i++)
        {
            prefix[i]=prefix[i-1]+nums[i];
        }
        long min = Long.MAX_VALUE;int index=-1;
        for(int i=0;i<nums.length-1;i++)
        {
            long a = prefix[i]/(i+1);
            long b = (prefix[nums.length-1]-prefix[i])/(nums.length-i-1);
            long diff = Math.abs(a - b);
            if(diff==0) return i;
            if(diff<min){
                min = diff;index=i;}
        }
        long diff = prefix[nums.length-1]/nums.length;
        if(diff<min){
                min = diff;index=nums.length-1;}
        return index;
    }
}