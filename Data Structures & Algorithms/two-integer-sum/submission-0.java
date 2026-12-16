class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hm=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            hm.put(nums[i],i);
        }
        for(int num:hm.keySet()){
            if(hm.containsKey(target-num)){
                return new int[]{hm.get(num),hm.get(target-num)};
            }
        }
        return new int []{0,0};
    }
}
