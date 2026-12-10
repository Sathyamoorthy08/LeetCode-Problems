class Solution {
    public String resultingString(String s) {
        Stack<Character> res = new Stack<>();
        StringBuilder output = new StringBuilder();
        int len = s.length();int i=0;
        while(i<len)
        {
            if(res.empty()){res.push(s.charAt(i));i++;}
            else{
                char ch = res.peek();
                char cur = s.charAt(i);
                if(ch+1 == cur|| ch-1 == cur || (cur == 'z' && ch == 'a') || (cur == 'a' && ch == 'z'))
                {
                    res.pop();i++;
                }
                else
                {
                    res.push(s.charAt(i));i++;
                }
            }
        }
        for(char ch:res)
        {
            output.append(ch);
        }
        return output.toString();
    }
}
