class Solution {
    HashMap<Character,Set<Character>> hash = new HashMap<>(); 
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        for(int i=0;i<mappings.length;i++)
        {
           hash.computeIfAbsent(mappings[i][0],k->new HashSet<>()).add(mappings[i][1]);
        }
        int start =0, end = sub.length()-1;
        int len = s.length();
        while(end<len)
        {
            if(match(s,sub,start)) return true;
            start++;end++;
        }
        return false;
        
    }
    boolean getHash(char ch1,char ch2)
    {
        if(hash.containsKey(ch1))
        {
            return hash.get(ch1).contains(ch2);
        }
        else return false;
    }
    boolean match(String s,String sub,int index)
    {
        int i=index;
        int length = sub.length() + index;
        while(i<length)
        {
            if(s.charAt(i) == sub.charAt(i-index) || getHash(sub.charAt(i-index),s.charAt(i)))
                i++;
            else return false;
        }
        return true;
    }
}