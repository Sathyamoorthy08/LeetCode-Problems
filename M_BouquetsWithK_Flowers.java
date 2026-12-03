class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        long total = (long)m*(long)k;
        if(total>bloomDay.length) return -1;
        int low = bloomDay[0],high = bloomDay[0];
        for(int i=1;i<bloomDay.length;i++)
        {
            if(high<bloomDay[i])
                high = bloomDay[i];
            if(low>bloomDay[i])
                low = bloomDay[i];
        }
        int ans = high;
        while(low<=high)
        {
            int mid = low + (high-low)/2;
            if(possible(bloomDay,m,k,mid))
            {
                ans = Math.min(ans,mid);
                high = mid-1;
            }
            else
            {
                low=mid+1;
            }
        }
        return ans;
    }
    
    public static boolean possible(int arr[],int m, int k,int day)
    {
        int count = 0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<=day)
            {
                count++;
                if(count==k)
                {
                    count = 0;
                    m--;
                }
            }
            else{
                count=0;
            }
        }
        return (m<=0);
    }
}
