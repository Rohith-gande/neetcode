class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        if(n<=1) return n;
        int l=0;
        int r=0;
        int max=Integer.MIN_VALUE;
        Map<Character,Integer> map=new HashMap<>();
        while(l<n && r<n){
            char ch=s.charAt(r);
            while(map.containsKey(ch)){
                map.remove(s.charAt(l));
                l++;
            }
            map.put(ch,1);
            max=Math.max(max,r-l+1);
            r++;
        }
        return max;
    }
}
