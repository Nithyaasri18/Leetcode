class Solution {
    public String clearDigits(String s) {

        Stack<Character> st=new Stack<>();

        for(char ch:s.toCharArray())
        {
            if(! Character.isDigit(ch))
            {
                st.push(ch);
            }
            else if(!st.isEmpty())
            {
                st.pop();
            }
        }
        StringBuilder res=new StringBuilder();
        for(char ch:st)
        {
            res.append(ch);
        }
        return res.toString();
        
    }
}