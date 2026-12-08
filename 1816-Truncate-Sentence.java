class Solution {
    public String truncateSentence(String s, int k) {

        String res="";
        String[]a=s.split(" ");
       for(int i=0;i<k;i++)
       {
        res+=a[i];
        if(i<k-1)
        {
            res+=" ";
        }
       }
       return res;
    }
}