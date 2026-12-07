class Solution {
    public int maxFreqSum(String s) {

        int vow_freq=0;
        int cons_freq=0;

        HashMap<Character,Integer> v=new HashMap<>();

        HashMap<Character,Integer> c=new HashMap<>();

        for(char ch:s.toCharArray())
        {
            if(ch=='a'|| ch=='e' || ch=='i' || ch=='o' || ch=='u')
            {
                v.put(ch,v.getOrDefault(ch,0)+1);
            }
            else{
                c.put(ch,c.getOrDefault(ch,0)+1);
            }    
        }
        for(int n:v.values())
        {
            vow_freq=Math.max(vow_freq,n);
        }
        for(int n:c.values())
        {
            cons_freq=Math.max(cons_freq,n);
        }
        return vow_freq + cons_freq;
        
        
    }
}