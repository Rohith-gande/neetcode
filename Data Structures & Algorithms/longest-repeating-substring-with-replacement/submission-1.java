class Solution {
    public int characterReplacement(String s, int k) {
        int n=s.length();
        int l=0;
        Map<Character,Integer> map=new HashMap<>();
        int maxFreq=0;
        int res=0;
        for(int r=0;r<n;r++){
           char ch=s.charAt(r);
           map.put(ch,map.getOrDefault(ch,0)+1);
           maxFreq=Math.max(maxFreq,map.get(ch));

           if((r-l+1)-maxFreq > k){
            char cl=s.charAt(l);
            
             map.put(cl,map.get(cl)-1);
             l++;
           }
           res=Math.max(res,r-l+1);

        }
        return res;
    }
}
