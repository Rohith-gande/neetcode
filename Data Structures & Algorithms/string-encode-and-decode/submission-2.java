
class Solution {

    public String encode(List<String> strs) {
        StringBuilder res=new StringBuilder();
        for(String s:strs){
            res.append(s).append('.');
        }
        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> res=new ArrayList<>();
        StringBuilder sb=new StringBuilder();
        for(char ch:str.toCharArray()){
            if(ch!='.'){
                sb.append(ch);
            }
            else{
                res.add(sb.toString());
                sb.setLength(0);
            }
        }
        return res;
    }

}
