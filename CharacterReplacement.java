class Solution {
    public int characterReplacement(String s, int k) {
        int[] hash = new int[26];
        int l=0,r=0,len = s.length(),maxlen = 0,max=0;
        while(r<len)
        {
            int cur = s.charAt(r)-'A';
            hash[cur]++;
            if(max<hash[cur]) max = hash[cur];
            if((r-l+1-max)<=k ){if(maxlen<(r-l+1))   maxlen = r-l+1;}
            else{
                hash[s.charAt(l)-'A']--;l++;
            }
            r++;
        }
        return maxlen;
    }
}