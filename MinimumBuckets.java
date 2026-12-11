class Solution {
    public int minimumBuckets(String hamsters) {
        int count = 0;
        char[] arr = hamsters.toCharArray();
        int i=0;
        while(i<arr.length)
        {
            if(arr[i] == 'H')
            {
                if(i>0 && arr[i-1] == 'B'){i++;continue;}
                if(i+1<arr.length && arr[i+1] == '.')
                {
                    arr[i+1] = 'B';
                    i+=2;count++;
                }
                else if(i>0 && arr[i-1] == '.'){arr[i-1] = 'B';count++;i++;}
                else return -1;

            }
            else i++;
        }
        return count;
    }
}