class Solution {
    public String decryptMessage(String s) {
        StringBuilder res = new StringBuilder();
        int start=0,end=0,len = s.length(),count=0;
        while(end<len)
        {
            while(start<len && !(s.charAt(start)>='a' && s.charAt(start)<='z'))
            {
                start++;
            }
            end = find(s,start,len);
            if(end==-1)break;
            int val = findVal(s,end+1,len);
            while(start<end)
            {
                char ch = s.charAt(start);
                count++;
                if((ch - 'a')<val)
                {
                    res.append((char)(ch+('z'-'a')-(val-1)));
                }
                else res.append((char)(ch-val));
                start++;
            }
            res.append(' ');count++;
        }
        res.delete(count-1,count);
        return res.toString();
    }
    public static int findVal(String s,int pos,int len)
    {
        int i=pos;
        int res = 0;
        while(i<len && s.charAt(i)!=' ')
        {
            res=res*10+(s.charAt(i)-'0');
            i++;
        }
        return res%26;
    }
    
    public static int find(String s,int pos,int len)
    {
        int i=pos;
        while(i<len)
        {
            if( s.charAt(i) == '#')    return i;
            i++;
        }
        return -1;
    }
}
