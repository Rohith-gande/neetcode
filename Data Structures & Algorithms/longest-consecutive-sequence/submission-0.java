class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums){
            set.add(num);
        }

        int max=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            int num=nums[i];
            int len=1;
            while(set.contains(num+1)){
                len++;
                num++;
            }
            max=Math.max(max,len);
        }

        return max;
    }
}
