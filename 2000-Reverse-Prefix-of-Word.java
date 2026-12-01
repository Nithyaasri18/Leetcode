class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder rev=new StringBuilder();

       int i=word.indexOf(ch);
       for(int j=i;j>=0;j--)
       {
        rev.append(word.charAt(j));
       }
       for(int j=i+1;j<word.length();j++)
       {
        rev.append(word.charAt(j));
       }
       return rev.toString();
    }
}