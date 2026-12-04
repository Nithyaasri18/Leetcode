class Solution {
    public int firstMatchingIndex(String s) {

        int ind=Integer.MAX_VALUE;
        char[]a=s.toCharArray();
        for(int i=0;i<s.length();i++)
        {
            if(a[i]==a[s.length()-i-1])
            {
                ind=Math.min(ind,i);
            } 
        
        }
        if(ind==Integer.MAX_VALUE)
        {
            return -1;
        }
        return ind;
    }
}