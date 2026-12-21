class Solution {
    public String minWindow(String s, String t) {
        if(t.isEmpty())return "";
        int n1=s.length();
        int n2=t.length();
        Map<Character,Integer> map=new HashMap<>();
        Map<Character,Integer> win=new HashMap<>();
        for(int i=0;i<n2;i++){
            map.put(t.charAt(i),map.getOrDefault(t.charAt(i),0)+1);
        }
        int l=0;
       int res[]={-1,-1};
        int min=Integer.MAX_VALUE;
        int need=map.size(), have=0;
        for(int r=0;r<n1;r++){
            char ch=s.charAt(r);
            win.put(ch,win.getOrDefault(ch,0)+1);
            if(map.containsKey(ch) && map.get(ch).equals(win.get(ch))){
                have++;
            }

            while(have==need){
                if((r-l+1)<min){
                min=r-l+1;
                res[0]=l;
                res[1]=r;
                }
                char cl=s.charAt(l);
                win.put(cl,win.get(cl)-1);

                if(map.containsKey(cl) && win.get(cl)<map.get(cl)){
                    have--;
                }
                l++;
            }
        }
        return min==Integer.MAX_VALUE?"":s.substring(res[0],res[1]+1);
    }
}
